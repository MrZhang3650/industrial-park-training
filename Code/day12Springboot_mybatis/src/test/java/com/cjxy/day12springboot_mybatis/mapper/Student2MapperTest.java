package com.cjxy.day12springboot_mybatis.mapper;

import com.cjxy.day12springboot_mybatis.domain.Student2;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;

@SpringBootTest
class Student2MapperTest {

    @Autowired
    private Student2Mapper student2Mapper;  // 注意这里使用Student2Mapper

    @Test
    void testAdd() {
        Student2 student = new Student2();
        student.setStudentNo("2024001");
        student.setName("李明");
        student.setGender("男");
        student.setAge(20);
        student.setMajor("计算机科学");
        student.setGrade("大一");
        student2Mapper.add(student);  // 调用Student2Mapper的add方法
    }

    @Test
    void testFindAll() {
        List<Student2> students = student2Mapper.findAll();
        for (Student2 s : students) {
            System.out.println(s);
        }
    }

    @Test
    void testFindByMajor() {
        List<Student2> students = student2Mapper.findByMajor("计算机科学");
        students.forEach(System.out::println);
    }
}
