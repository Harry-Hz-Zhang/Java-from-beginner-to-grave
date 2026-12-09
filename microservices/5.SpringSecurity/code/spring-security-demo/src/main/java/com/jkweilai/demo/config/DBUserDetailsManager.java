package com.jkweilai.demo.config;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.jkweilai.demo.entity.User;
import com.jkweilai.demo.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collection;

@Component
@RequiredArgsConstructor
public class DBUserDetailsManager implements UserDetailsManager, UserDetailsPasswordService {

    private final UserMapper userMapper;

    @Override
    public UserDetails updatePassword(UserDetails user, String newPassword) {
        return null;
    }

    @Override
    public void createUser(UserDetails userDetails) {
        // 在这个方法中完成用户信息的插入。保存到数据库当中。
        // 把 UserDetails 对象的信息再转换成普通的用户信息。
        User user = new User();
        user.setUsername(userDetails.getUsername());
        user.setPassword(userDetails.getPassword()); // 这个密码就是加密后的密码了。
        user.setEnabled(true); // 表示用户刚保存的时候就是启用的。

        userMapper.insert(user);
    }

    @Override
    public void updateUser(UserDetails user) {

    }

    @Override
    public void deleteUser(String username) {

    }

    @Override
    public void changePassword(String oldPassword, String newPassword) {

    }

    @Override
    public boolean userExists(String username) {
        return false;
    }



    // 通过用户名加载用户的信息。
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // 封装查询条件：根据用户名获取用户的信息。（MP）
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);

        // 根据用户名获取用户信息。
        User user = userMapper.selectOne(queryWrapper);

        if(user == null){
            throw new UsernameNotFoundException("Username not found");
        }

        // 从数据库当中查询这个用户所关联的权限
        Collection<GrantedAuthority> authorities = new ArrayList<>();

        // 给用户授权（正常来说这个用户拥有什么权限，应该从数据库当中查询，不应该写死。）
        /*authorities.add(new GrantedAuthority(){
            @Override
            public String getAuthority() {
                return "USER_LIST";
            }
        });*/

        // 用户拥有了两个权限。
        //authorities.add(() -> "USER_LIST");
        //authorities.add(() -> "USER_ADD");

        // 用户信息是存在的
        /*return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.getEnabled(),
                true,  // 账户未过期
                true, // 认证未过期
                true, // 账户未锁定
                authorities
        );*/

        // 用户  和   角色  关联。
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .accountExpired(false)
                .credentialsExpired(false)
                .accountLocked(false)
                .disabled(false)

                // 角色
                //.roles("ADMIN", "ROOT")
                //.roles("ROOT")

                // 权限
                .authorities("USER_ADD", "USER_EDIT")

                .build();
    }
}
