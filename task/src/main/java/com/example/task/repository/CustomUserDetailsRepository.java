package com.example.task.repository;

import org.apache.ibatis.annotations.Mapper;
import com.example.task.model.TUser;

@Mapper
public interface CustomUserDetailsRepository {
    /**
     * ログイン画面で入力されたユーザーを検索する
     * @return
     */
    TUser findUser(String userId);
}
