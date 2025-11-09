package com.system.entity;

/**
 * 管理员实体类
 * 用于存储管理员账户信息
 */
public class Admin {
    private String username; // 用户名
    private String password; // 密码

    /**
     * 无参构造方法
     */
    public Admin() {
    }

    /**
     * 带参构造方法
     * @param username 用户名
     * @param password 密码
     */
    public Admin(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * 获取用户名
     * @return 用户名
     */
    public String getUsername() {
        return username;
    }

    /**
     * 设置用户名
     * @param username 用户名
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * 获取密码
     * @return 密码
     */
    public String getPassword() {
        return password;
    }

    /**
     * 设置密码
     * @param password 密码
     */
    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Admin{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}