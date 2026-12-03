package org.harry.spring.bean1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service(value = "userServiceBean")
public class UserService {

//    @Autowired  // 默认根据类型 自动装配
//    UserDao 接口下会有多个 bean 实例
//    private UserDao userDao;
    @Autowired
    @Qualifier("UserDaoImplForOracleBean")
    private UserDao userDao;

    public void setUserDao(UserDao userDao){
        this.userDao = userDao;
    }

    public void save() {
        userDao.insert();
    }
}
