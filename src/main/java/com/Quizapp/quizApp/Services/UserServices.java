package com.Quizapp.quizApp.Services;

import com.Quizapp.quizApp.Model.User;
import com.Quizapp.quizApp.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServices {

    @Autowired
    UserRepository userRepository;

    //method for save user
   public void save(String name){
       User user = new User();
       user.setUserName(name);
       userRepository.save(user);
   }
}
