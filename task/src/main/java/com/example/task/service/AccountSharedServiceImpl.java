package com.example.task.service;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.task.model.TUser;
import com.example.task.repository.CustomUserDetailsRepository;

@Service
public class AccountSharedServiceImpl implements AccountSharedService {
    /**
     * ユーザー情報リポジトリ
     */
    private CustomUserDetailsRepository customUserDetailsRepository;

    /**    (non-Javadoc)
     *  ユーザー情報取得
     * @see com.example.task.service.AccountSharedService#findUser(java.lang.String)
     */
    @Override
    public TUser findUser(String userId) {
        // ユーザー情報を取得する
        TUser user = customUserDetailsRepository.findUser(userId);
        if (user == null) {
            throw new UsernameNotFoundException("The given account is not found! username=" + userId);
        }
        return user;
    }
}
