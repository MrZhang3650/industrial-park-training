package com.cjxy.day12springboot_mybatis.mapper;

import com.cjxy.day12springboot_mybatis.domain.Student;
import com.cjxy.day12springboot_mybatis.query.StudentQuery;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

/**
 * @author huangjie
 * @date 2025/10/16
 */
@SpringBootTest
class StudentMapperTest {
    //注入mapper层
    @Autowired
    private StudentMapper studentMapper;
    @Test
    void selectAll() {
        studentMapper.selectAll();
    }

    @Test
    void getOne() {
        studentMapper.getOne(2L);
    }

    @Test
    void insert() {
        studentMapper.insert(new Student(null,"朱祁玉",44,"男",new Date(),"156666666660"));
    }

    @Test
    void update() {
        //在修改时，传递的是全部数据，但是需求仅仅是根据Id修改年龄，那么就只需要传递id和age，
        //Student student = new Student(8L, "朱祁玉",44,"男",new Date(),"156666666660");
        //根据Id修改年龄
        Student student = new Student(8L, null, 88, null, null, null);
        studentMapper.update(student);
    }

    @Test
    void delete() {
        studentMapper.delete(7L);
    }

    @Test
    void getStuentByName(){
        studentMapper.getStuentByName("祁");
    }

    @Test
    void getByTableName(){
        studentMapper.getByTableName("t_student");
    }

    @Test
    public void getStudentByNameAndAge() throws Exception{
        StudentQuery studentQuery = new StudentQuery();
        //studentQuery.setName("朱");
        studentQuery.setAge(38);
        studentMapper.getStudentByNameAndAge(studentQuery);
    }
}