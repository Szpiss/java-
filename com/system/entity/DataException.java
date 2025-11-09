package com.system.entity;

/**
 * 自定义数据异常类
 * 用于处理数据重复、不存在等业务错误
 */
public class DataException extends Exception {
    /**
     * 构造方法
     * @param message 异常信息
     */
    public DataException(String message) {
        super(message);
    }
}