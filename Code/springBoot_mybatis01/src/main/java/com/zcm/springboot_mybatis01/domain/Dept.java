package com.zcm.springboot_mybatis01.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Dept {
    private Integer id;
    private String name;
    private String location;

}
