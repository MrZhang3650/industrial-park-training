package com.zcm.day14springboot_mybatis_1018.mapper;

import com.zcm.day14springboot_mybatis_1018.entity.Dept;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.data.repository.query.Param;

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
public interface DeptMapper {
    int insert(Dept dept); // 新增部门
    int deleteById(Long id); // 删除部门
    int update(Dept dept); // 更新部门
    Dept selectById(Long id); // 根据ID查询部门
    List<Dept> selectAll(); // 查询所有部门
    List<Dept> selectByPage(@Param("offset") int offset, @Param("limit") int limit); // 分页查询
    int countByName(String deptName); // 检查部门名是否存在
}
