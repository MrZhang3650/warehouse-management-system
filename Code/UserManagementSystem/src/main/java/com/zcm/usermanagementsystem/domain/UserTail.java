package com.zcm.usermanagementsystem.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("usertail")
public class UserTail {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private String phone;
    private String password;
    private String address;
    //指定表字段
    @TableField("storeId")
    private Integer storeId;
    private String status;
}
