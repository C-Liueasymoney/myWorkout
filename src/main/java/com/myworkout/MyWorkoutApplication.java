package com.myworkout;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * MyWorkout 应用启动类
 */
@SpringBootApplication
@MapperScan("com.myworkout.mapper")
public class MyWorkoutApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyWorkoutApplication.class, args);
    }
}
