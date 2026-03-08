package org.example.jpa_enset.repositories;

import org.example.jpa_enset.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,String> {
    User findUserByUsername(String userName);
}
