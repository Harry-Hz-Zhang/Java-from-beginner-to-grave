package com.jkweilai.xxljobdemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public void doSome(){
        System.out.println("do some!");
    }

    public void doOther(){
        System.out.println("do other!");
    }
}