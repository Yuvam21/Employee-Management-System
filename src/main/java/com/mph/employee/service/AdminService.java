package com.mph.employee.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mph.employee.DAO.UserRepository;
import com.mph.employee.exception.InvalidContactNumberException;
import com.mph.employee.model.User;

@Service
public class AdminService
{
	private final UserRepository userrepo;
	private final PasswordEncoder passwordEncoder;
	public AdminService(UserRepository userrepo)
	{ 
		this.userrepo = userrepo;
		this.passwordEncoder = new BCryptPasswordEncoder();
	}
	
	//Add new user
	@Transactional
	public User addUser(User user)
	{
		String contact = user.getContact();
		if (contact == null || !contact.matches("^[0-9]{10}$"))
		{ 
			throw new InvalidContactNumberException( "Contact number must be exactly 10 digits and contain only numbers" );
		}
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userrepo.save(user);
	}
	
	//ListOfUsers
	@Transactional(readOnly=true)
	public List<User> getAllUsers()
	{
		return (List<User>) userrepo.findAll();
	}
	
	//Edit user
	@Transactional
	public Optional<User> updateUser(Long id, User updatedUser)
	{
		Optional<User> existingOpt = userrepo.findById(id);
		if(existingOpt.isPresent())
		{
			User existing = existingOpt.get();
			existing.setName(updatedUser.getName());
			existing.setEmail(updatedUser.getEmail());
			existing.setContact(updatedUser.getContact());
			existing.setDepartment(updatedUser.getDepartment());
			existing.setDesignation(updatedUser.getDesignation());
			existing.setRole(updatedUser.getRole());
			
			return Optional.of(userrepo.save(existing));
		}
		
		return Optional.empty();
	}
	
	//get user by Id
	@Transactional(readOnly=true)
	public Optional<User> getUserById(Long id) 
	{ 
		return userrepo.findById(id);
	}
	
	//delete user by Id
	@Transactional
	public void deleteUser(Long id)
	{
		userrepo.deleteById(id);
	}
	
	//delete by username
	@Transactional
	public void deleteUserOtherMethod(String username)
	{
		User user = userrepo.findByUsername(username).get();
		userrepo.delete(user);
	}
	
	//get paginated list of users
	@Transactional(readOnly=true)
	public Page<User> getUsersPaginated(int page, int size)
	{
		Pageable pageable = PageRequest.of(page, size);
		return userrepo.findAll(pageable);
		
	}
	
}
