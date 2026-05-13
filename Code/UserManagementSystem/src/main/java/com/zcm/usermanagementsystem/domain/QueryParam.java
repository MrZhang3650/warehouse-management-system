package com.zcm.usermanagementsystem.domain;

import lombok.Data;
import java.util.HashMap;

/**
 * 分页查询参数
 */
@Data
public class QueryParam {
    //默认
    private static int PAGE_SIZE = 20;
    private static int PAGE_NUM = 1;
    //变量
    private int pageSize = PAGE_SIZE;
    private int pageNum = PAGE_NUM;
    //参数封装
    private HashMap param =new HashMap();
}