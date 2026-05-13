package com.zcm.day14springboot_mybatis_1018.mapper;

import com.zcm.day14springboot_mybatis_1018.entity.Employee;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： ZhangChenMing
 * @date： 周六 2025-10-18
 * @description：
 * @modifiedBy：
 * @version:
 */
@Mapper
public interface EmployeeMapper {
    List<Employee> findAll(); // 查询所有员工
    Employee findById(Long id); // 根据ID查询员工
    int insert(Employee employee); // 新增员工
    int update(Employee employee); // 更新员工
    int deleteById(Long id); // 删除员工
}
