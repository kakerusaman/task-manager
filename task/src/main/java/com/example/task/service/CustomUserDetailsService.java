package com.example.task.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.task.model.TUser;
import com.example.task.repository.CustomUserDetailsRepository;

@Service
@Transactional  
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private  CustomUserDetailsRepository customUseerDetailsRepository;

    @Override
    public UserDetails loadUserByUsername(String userId) throws UsernameNotFoundException {
        // ユーザー情報を取得する
        TUser user = customUseerDetailsRepository.findUser(userId);

        if (user == null) {
            throw new UsernameNotFoundException("ユーザーが見つかりません: " + userId);
        }

        return new AccountUserDetails(user, "1", "1");
    }
}
