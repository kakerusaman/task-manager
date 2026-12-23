package com.example.task.model;

import java.time.OffsetDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TUser {
    /**
     * ID
     */
    private long id;
    /**
     * ユーザーID
     */
    private String username; 
    /**
     * パスワード
     */
    private String passwordHash;
    /**
     * 作成時間
     */
    private OffsetDateTime createdAt;
}
