package com.example.task.service;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.task.model.TUser;

public class AccountUserDetails implements UserDetails {

    /**
     * ユーザー情報
     */
    private TUser user;

    /**
     * 認証誤り許容回数
     */
    private String lockoutNum;

    /**
     * ロック許容回数
     */
    private String passwordNum;

    public AccountUserDetails(TUser user, String lockoutNum, String passwordNum) {
        this.user = user;
        this.lockoutNum = lockoutNum;
        this.passwordNum = passwordNum;
    }
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(user.getRole()));
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }
}
