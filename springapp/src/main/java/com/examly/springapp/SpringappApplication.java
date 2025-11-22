package com.examly.springapp;

import java.sql.Connection;
import java.sql.DriverManager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringappApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringappApplication.class, args);
        connect();
    }
    public static  void connect()
    {
        String url="jdbc:postgresql://localhost:5432/AppDevelopment";
        String username="postgres";
        String password="5432";

        try(Connection conn=DriverManager.getConnection(url, username, password);)
        {
            if(conn!=null)
            {
                System.out.println("connection success");
            }
        }
        catch(Exception e)
        {
            System.out.println("connection unsuccessfull "+e.getMessage());
        }
    }
}