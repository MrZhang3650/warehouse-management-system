package com.zcm.hp.common;

import com.zcm.hp.bean.TbUser;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/*
*   @Author zcm
*
* */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActiveUser {
    //用户名
    private TbUser tbUser;

    //用户角色
    private List<String> roles;

    //用户权限
    private List<String> permission;
}
