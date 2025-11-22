package com.tss.security.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tss.security.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	Optional <User> findByUsername(String Username);
	
	boolean existsByUsername(String username);

}
