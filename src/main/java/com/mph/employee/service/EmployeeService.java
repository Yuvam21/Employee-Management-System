package com.mph.employee.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mph.employee.DAO.UserRepository;
import com.mph.employee.model.User;

@Service
public class EmployeeService
{
	private static final Logger log = LoggerFactory.getLogger(EmployeeService.class);
	@Autowired
	private UserRepository userrepo;
	
	@Transactional(readOnly=true)
	public List<User> getAllEmployees()
	{
		return userrepo.findAll();
	}
	
//	@Transactional(readOnly=true)
//	public List<User> fetchUsersInParallel()
//	{
//		int batchSize=5;
//		
//		long startTime = System.currentTimeMillis();		
//		long totalRows = userrepo.count();//without knowing number of rows
//		
//		int totalThreads = (int) Math.ceil((double)totalRows/batchSize);
//		
//		ExecutorService executor = Executors.newFixedThreadPool(totalThreads);
//		
//		List<Callable<List<User>>> tasks = new ArrayList<>();
//		
//		for(int i=0;i<totalThreads;i++)
//		{
//			final int pageIndex = i;
//			
//			tasks.add(()->{
//				Pageable pageable = PageRequest.of(pageIndex, batchSize);
//				List<User> users = userrepo.findUsers(pageable);
//				System.out.println("Thread "+Thread.currentThread().getName()+
//						" fetched "+users.size()+"users.");
//				return users;
//				
//			});
//		}
//		
//		List<User> allUsers = new ArrayList<>();
//		
//		try {
//			List<Future<List<User>>> results = executor.invokeAll(tasks);
//			for(Future<List<User>> future : results)
//			{
//				allUsers.addAll(future.get());
//			}
//		}
//		catch(Exception e)
//		{
//			e.printStackTrace();
//		}finally {
//			executor.shutdown();
//		}
//		long endTime = System.currentTimeMillis();
//		long duration = endTime-startTime;
//		log.info("Total time taken: {} ms", duration);
//		
//		return allUsers;
//	}
	
	@Transactional(readOnly=true)
	public List<User> fetchUsersInParallel()
	{
		int batchSize = 5;
		
		long startTime = System.currentTimeMillis();
		ExecutorService executor = Executors.newFixedThreadPool(8);
		
		List<User> allUsers = Collections.synchronizedList(new ArrayList<>());
		List<Future<?>> future = new ArrayList<>();
		
		UserBatchIterator iterator = new UserBatchIterator(userrepo,batchSize);
		
		while(iterator.hasNext())
		{
			List<User> batch = iterator.next();
			future.add(executor.submit(() -> {
				log.info("Thread {} fetched {} users. ",Thread.currentThread().getName(), batch.size());
				allUsers.addAll(batch);
			}));
		}
		
		for(Future<?> f : future)
		{
			try {
				f.get();
			}
			catch(Exception e)
			{
				log.error("Error in task",e);
			}
		}
		
		long endTime = System.currentTimeMillis();
		long duration = endTime-startTime;
		log.info("Total time taken: {} ms", duration);
		
		executor.shutdown();
		
		return allUsers;
	}
	
	

}
