package com.zcm.hp.vo;

import com.zcm.hp.bean.Leftmenu;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class LeftMenuVo extends Leftmenu {
    private Integer page = 1;
    private Integer limit = 10;
}
