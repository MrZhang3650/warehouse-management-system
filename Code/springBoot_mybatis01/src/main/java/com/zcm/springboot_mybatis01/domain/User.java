package com.zcm.springboot_mybatis01.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User {

    @Schema(description = "用户id",example = "1")
    private Integer id;
    @Schema(description = "用户名",example = "zcm")
    private String username;
    @Schema(description = "密码",example = "123456")
    private String password;
    @Schema(description = "姓名",example = "张三")
    private String name;
}
