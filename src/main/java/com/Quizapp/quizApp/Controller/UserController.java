package com.Quizapp.quizApp.Controller;

import com.Quizapp.quizApp.Services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserServices userServices;

    //api for save user
    @PostMapping("/save")
   public void save(@RequestBody String name){
        userServices.save(name);
    }
}
