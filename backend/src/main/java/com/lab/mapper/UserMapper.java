package com.lab.mapper;

import com.lab.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    
    User selectByUsername(@Param("username") String username);
    
    int insert(User user);
    
    int updateById(User user);
}
