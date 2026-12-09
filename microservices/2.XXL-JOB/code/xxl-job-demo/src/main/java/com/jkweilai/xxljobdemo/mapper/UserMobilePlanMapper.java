package com.jkweilai.xxljobdemo.mapper;

import com.jkweilai.xxljobdemo.entity.UserMobilePlan;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface UserMobilePlanMapper {

    @Select("select * from t_user_mobile_plan")
    List<UserMobilePlan> selectAll();

    @Select("select * from t_user_mobile_plan where mod(id, #{shardTotal}) = #{shardIndex}")
    List<UserMobilePlan> selectByMod(@Param("shardIndex") int shardIndex, @Param("shardTotal") int shardTotal);
}