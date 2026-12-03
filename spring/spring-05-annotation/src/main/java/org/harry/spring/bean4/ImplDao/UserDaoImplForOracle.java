package org.harry.spring.bean4.ImplDao;

import org.harry.spring.bean4.UserDao;
import org.springframework.stereotype.Repository;

@Repository("UserDaoImplForOracleBean")
public class UserDaoImplForOracle implements UserDao {
    @Override
    public void insert() {
        System.out.println("保存信息到 Oracle");
    }
}