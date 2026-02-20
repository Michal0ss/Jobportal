package com.Michal0ss.jobportal.repository;

import com.Michal0ss.jobportal.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsersRepository extends JpaRepository<Users, Integer> //<encja, typ>
{
    Optional<Users> findByEmail(String email); // spring data JPA automatycznie wygeneruje zapytanie na podstawie nazwy metody
}
