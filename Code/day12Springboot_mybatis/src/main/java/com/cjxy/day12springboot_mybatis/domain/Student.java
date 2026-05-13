package com.cjxy.day12springboot_mybatis.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import java.util.Date;

@Data//get set方法
@AllArgsConstructor//全参构造
@NoArgsConstructor//无参构造
@ToString
public class Student {

    private Long id;
    private String         name;
    private Integer age;
    private String         gender;
    private Date birthday;
    private String       tel;

}
