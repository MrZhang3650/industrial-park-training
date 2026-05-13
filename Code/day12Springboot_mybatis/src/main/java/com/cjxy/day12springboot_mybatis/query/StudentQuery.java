package com.cjxy.day12springboot_mybatis.query;

import lombok.Data;

/**
 * 需求：根据学员名称和年龄查询数据
 * - 条件对象：条件查询时，如果有多个条件通常会封装一个对象用于存储条件数据
 * - 条件对象命名规则：query.XxxQuery
 */
@Data
public class StudentQuery {
    private String         name;
    private Integer age;

}
