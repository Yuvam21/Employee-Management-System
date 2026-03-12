package com.mph.employee.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.mph.employee.model.User;

public interface UserRepository extends JpaRepository<User, Long>
{
	Optional<User> findByUsername(String username);
	
	@Query("SELECT u FROM User u ORDER BY u.id ASC")
	List<User> findUsers(Pageable pageable);
}
