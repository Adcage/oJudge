package com.oJudge.BaseTest;

import lombok.Data;

public class LombokTest {
    public static void main(String[] args) {
        User user = new User();
        user.setUserAccount("admin");
        user.setUserName("管理员");
        System.out.println(user);
    }
}

@Data
class User{
    private String userName;
    private String userAccount;
    private String userAvatar;
    private String userRole;
    private String createTime;
    private String password;
}