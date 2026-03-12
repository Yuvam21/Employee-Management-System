package com.mph.employee.service;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.mph.employee.DAO.UserRepository;
import com.mph.employee.model.User;

public class UserBatchIterator implements Iterator<List<User>>
{
	private final UserRepository userRepo;
	private final int batchSize;
	private int currentPage=0;
	private List<User> currentBatch;
	
	public UserBatchIterator(UserRepository userRepo, int batchSize)
	{
		this.userRepo=userRepo;
		this.batchSize=batchSize;
		fetchNextBatch();
	}
	
	private void fetchNextBatch() 
	{
        Pageable pageable = PageRequest.of(currentPage, batchSize);
        currentBatch = userRepo.findUsers(pageable);
        currentPage++;
    }
	@Override
	public boolean hasNext() {
		
		return currentBatch != null && !currentBatch.isEmpty();
	}

	@Override
	public List<User> next() {
		if(!hasNext())
		{
			throw new NoSuchElementException();
		}
		List<User> batch = currentBatch;
		fetchNextBatch();
		return batch;
	}
	
}
