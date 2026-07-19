package com.cfs.E_commerce.repo;

import com.cfs.E_commerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {

    User findByEmail(String email);

}
