package com.cjxy.day12springboot_mybatis.mapper;

import com.cjxy.day12springboot_mybatis.domain.Student2;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface Student2Mapper {
    // 新增学生
    void add(Student2 student2);

    // 查询所有学生
    List<Student2> findAll();

    // 根据专业查询学生
    List<Student2> findByMajor(String major);
}
