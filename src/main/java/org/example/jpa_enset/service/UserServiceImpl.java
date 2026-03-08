package org.example.jpa_enset.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.example.jpa_enset.entities.Role;
import org.example.jpa_enset.entities.User;
import org.example.jpa_enset.repositories.RoleRepository;
import org.example.jpa_enset.repositories.UserRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Transactional
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;
    private RoleRepository roleRepository;

    @Override
    public User addNewUser(User user) {
        user.setUserId(UUID.randomUUID().toString());
        return userRepository.save(user);
    }

    @Override
    public Role addNewRole(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public User findByUserName(String userName) {
        return userRepository.findByUsername(userName);
    }

    @Override
    public Role findByRoleName(String roleName) {
        return roleRepository.findByRoleName(roleName) ;
    }

    @Override
    public void addRoleToUser(String username, String roleName) {
        User user= findByUserName(username);
        Role role=findByRoleName(roleName);
        if (user.getRoles()!=null){
             user.getRoles().add(role);
             role.getUsers().add(user);
        }

    }

    @Override
    public User authentificate(String userName, String password){
        User user=userRepository.findByUsername(userName);
        if (user==null)
            throw new RuntimeException("Bad credentials");
        if (BCrypt.checkpw(password, user.getPassowrd())) {
            return user;
    }
        throw new RuntimeException("Bad credentials");
    }
}
