package com.zcm.hp.vo;

import com.zcm.hp.bean.TbUser;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class UserVo extends TbUser {

    private Integer page = 1;
    private Integer limit = 10;
}
