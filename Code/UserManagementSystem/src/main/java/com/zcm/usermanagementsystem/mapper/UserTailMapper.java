package com.zcm.usermanagementsystem.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.zcm.usermanagementsystem.domain.UserTail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


@Mapper
public interface UserTailMapper extends BaseMapper<UserTail> {
    void updatePasswordByNames(@Param(Constants.WRAPPER)QueryWrapper<UserTail> wrapper,@Param("password")String password);
}
