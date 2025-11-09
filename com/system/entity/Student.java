package com.system.entity;

/**
 * 学生实体类
 * 用于存储学生基本信息
 */
public class Student {
    private String studentId; // 学号（唯一）
    private String name;      // 姓名
    private String gender;    // 性别
    private int age;          // 年龄（15-30岁）
    private String className; // 班级

    /**
     * 无参构造方法
     */
    public Student() {
    }

    /**
     * 带参构造方法
     * @param studentId 学号
     * @param name 姓名
     * @param gender 性别
     * @param age 年龄
     * @param className 班级
     */
    public Student(String studentId, String name, String gender, int age, String className) {
        this.studentId = studentId;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.className = className;
    }

    /**
     * 获取学号
     * @return 学号
     */
    public String getStudentId() {
        return studentId;
    }

    /**
     * 设置学号
     * @param studentId 学号
     */
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    /**
     * 获取姓名
     * @return 姓名
     */
    public String getName() {
        return name;
    }

    /**
     * 设置姓名
     * @param name 姓名
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取性别
     * @return 性别
     */
    public String getGender() {
        return gender;
    }

    /**
     * 设置性别
     * @param gender 性别
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    /**
     * 获取年龄
     * @return 年龄
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置年龄
     * @param age 年龄
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * 获取班级
     * @return 班级
     */
    public String getClassName() {
        return className;
    }

    /**
     * 设置班级
     * @param className 班级
     */
    public void setClassName(String className) {
        this.className = className;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", age=" + age +
                ", className='" + className + '\'' +
                '}';
    }
}