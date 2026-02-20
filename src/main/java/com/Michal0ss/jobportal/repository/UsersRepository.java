package com.Michal0ss.jobportal.repository;

import com.Michal0ss.jobportal.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends JpaRepository<Users, Integer> {
}
