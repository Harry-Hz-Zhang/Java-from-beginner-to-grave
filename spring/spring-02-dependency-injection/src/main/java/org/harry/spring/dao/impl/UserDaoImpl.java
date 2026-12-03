package org.harry.spring.dao.impl;

import org.harry.spring.dao.UserDao;

public class UserDaoImpl implements UserDao {
    @Override
    public void insert() {
        System.out.println("插入数据成功");
    }
}
