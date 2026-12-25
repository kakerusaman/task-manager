package com.example.task.service;

import com.example.task.model.TUser;

/**
 * ログイン共通サービス
 * AccountSharedService
 */
public interface AccountSharedService {
    
    /**
     * ユーザー検索
     */
    TUser findUser(String userId);

    /////////////////////////////////////////未来のため

    /**
     * パスワード誤り回数加算
     */
    // boolean updateWrongCnt(TUser user);

    /**
     * パスワード誤り情報クリア
     */
    // boolean clearCnt(TUser user);
}
