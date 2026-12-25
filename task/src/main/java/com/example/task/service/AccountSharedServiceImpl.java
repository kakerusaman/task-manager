package com.example.task.service;

import org.springframework.stereotype.Service;

import com.example.task.model.TUser;
import com.example.task.repository.CustomUserDetailsRepository;

@Service
public class AccountSharedServiceImpl implements AccountSharedService {
    /**
     * ユーザー情報リポジトリ
     */
    private CustomUserDetailsRepository customUserDetailsRepository;

    @Override
    public TUser findUser(String userId) {
        TUser user = customUserDetailsRepository.findUser(userId);
        return user;
    }
}
