package org.example.service;

import org.springframework.stereotype.Service;

import lombok.Getter;
import lombok.Setter;

@Service
public class UserService
{

    @Getter
    @Setter
    public static class User{
        private String name;

        private int age;

        private String address;

        public User(String name, int age, String address) {
            this.name = name;
            this.age = age;
            this.address = address;
        }
    }

    private User user;

    public UserService(){
        user = new User("john doe", 23, "Bangalore, India");
    }

    public void logIn(){
        System.out.println("Logging user in");
    }

    public void logout() throws Exception{
        System.out.println("logging user out");
        throw new Exception("unable to logout the user");
    }

}