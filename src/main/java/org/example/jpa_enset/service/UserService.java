package org.example.jpa_enset.service;

import org.example.jpa_enset.entities.Role;
import org.example.jpa_enset.entities.User;

public interface UserService {
    User addNewUser(User user);
    Role addNewRole(Role role);
    User findByUserName(String userName);
    Role findByRoleName(String roleName);
    void addRoleToUser(String username, String roleName);
    User authentificate(String useName, String password);
}
