package org.example.jpa_enset;

import org.example.jpa_enset.entities.Role;
import org.example.jpa_enset.entities.User;
import org.example.jpa_enset.service.UserService;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JpaEnsetApplication {

    public static void main(String[] args) {
        SpringApplication.run(JpaEnsetApplication.class, args);
    }

    @Bean
    CommandLineRunner start(UserService  userService){
        return args ->{
            User user1=new User();
            user1.setUsername("user1");
            user1.setPassowrd(BCrypt.hashpw("12345", BCrypt.gensalt()));
            userService.addNewUser(user1);

            User user2=new User();
            user2.setUsername("admin");
            user2.setPassowrd(BCrypt.hashpw("12345", BCrypt.gensalt()));
            userService.addNewUser(user2);

            Role role1=new Role();
            role1.setRoleName("STUDENT");
            role1.setDescription("This is a student ...");
            userService.addNewRole(role1);

            Role role2=new Role();
            role2.setRoleName("USER");
            role2.setDescription("This is a user ...");
            userService.addNewRole(role2);

            Role role3=new Role();
            role3.setRoleName("ADMIN");
            role3.setDescription("This is a admin ...");
            userService.addNewRole(role3);

            userService.addRoleToUser("user1","STUDENT");
            userService.addRoleToUser("user1","USER");
            userService.addRoleToUser("admin","STUDENT");
            userService.addRoleToUser("admin","ADMIN");

            try{
                User u1=userService.authentificate("user1","12345");
                System.out.println(u1.getUserId());
                System.out.println(u1.getUsername());
                System.out.println("Roles => ");
                u1.getRoles().forEach(r->{
                    System.out.println("Role : "+r);
                });

            }catch (Exception exception){
                exception.printStackTrace();
            }

        };
    }

}

