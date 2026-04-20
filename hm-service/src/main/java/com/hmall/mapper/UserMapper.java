package com.hmall.mapper;

import com.hmall.domain.po.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper {
    User selectById(@Param("id") Long id);

    User selectByUsername(@Param("username") String username);

    void updateMoney(@Param("userId") Long userId, @Param("totalFee") Integer totalFee);
}