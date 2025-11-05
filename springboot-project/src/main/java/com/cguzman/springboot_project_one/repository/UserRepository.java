package com.cguzman.springboot_project_one.repository;

import com.cguzman.springboot_project_one.entity.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository  extends CrudRepository<User, Integer> {
}
