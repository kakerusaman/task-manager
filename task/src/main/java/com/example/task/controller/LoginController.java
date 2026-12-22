package com.example.task.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


/**
 * ログインコントローラー
 * LoginController
 */

@Controller 
public class LoginController {
    
    /**
     * ログイン処理
     */
    @RequestMapping(value = "login", method=RequestMethod.POST)
    public String login(Model model) {
        
        return "OK";
    }
    
}
