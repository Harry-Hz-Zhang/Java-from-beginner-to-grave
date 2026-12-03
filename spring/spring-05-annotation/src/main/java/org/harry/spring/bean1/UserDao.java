package org.harry.spring.bean1;

import org.springframework.stereotype.Repository;

//@Repository(value = "userDaoBean")
//public class UserDao {
//    public void insert() {
//        System.out.println("insert success !!");
//    }
//}

public interface UserDao {
    void insert();
}