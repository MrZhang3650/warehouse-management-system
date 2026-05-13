package com.zcm.usermanagementsystem.utils;

import lombok.Data;

@Data
public class Result {
    //状态码
    private int code;//200  400
    //响应信息
    private String msg;//成功/失败
    //总记录数
    private Long total;
    //数据
    private Object data;

    //不带数据
    public static Result fail() {
        return result(400,"响应失败!",0L,null);
    }
    public static Result success() {
        return result(200,"访问成功!",0L,null);
    }

    //带数据的
    public static Result success(Object data) {
        return result(200,"访问成功!",0L,data);
    }
    //又带数据又带数量的
    public static Result success(Object data,Long total) {
        return result(200,"访问成功!",total,data);
    }

    /**
     * 设置值并且返回result对象
     * @param code
     * @param msg
     * @param total
     * @param data
     * @return
     */
    public static Result result(int code, String msg, Long total, Object data) {
        Result result = new Result();
        result.setCode(code);
        result.setMsg(msg);
        result.setTotal(total);
        result.setData(data);
        return result;
    }
}
