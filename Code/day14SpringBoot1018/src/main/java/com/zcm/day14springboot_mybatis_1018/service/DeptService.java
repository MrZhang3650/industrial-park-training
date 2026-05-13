package com.zcm.day14springboot_mybatis_1018.service;

import com.zcm.day14springboot_mybatis_1018.entity.Dept;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： ZhangChenMing
 * @date： 周六 2025-10-18
 * @description：
 * @modifiedBy：
 * @version:
 * 部门服务接口
 * 定义部门相关的业务逻辑方法
 * 包括部门的增删改查等操作
 */
public interface DeptService {
    /**
     * 创建新部门
     * @param dept 部门实体对象
     * @return 创建结果
     * @throws RuntimeException 创建失败时抛出异常
     */
    Dept createDept(Dept dept) throws RuntimeException;

    /**
     * 根据ID查询
     * @Param("id") Long id 部门ID
     * @return 部门实体对象
     * @throws RuntimeException 部门不存在时抛出异常
     */
    Dept getDeptById(Long id) throws RuntimeException;

    /**
     * 获取所有部门列表
     * @return 部门列表
     */
    List<Dept> getAllDepts();

    /**
     * 更新部门信息
     * @param id 部门ID
     * @param dept 更新的部门实体对象
     * @return 更新结果
     * @throws RuntimeException 部门不存在时抛出异常
     */
    Dept updateDept(Long id, Dept dept) throws RuntimeException;

    /**
     * 删除部门
     * @param id 部门ID
     * @throws RuntimeException 当部门下存在员工时抛出异常
     */
    void deleteDept(Long id) throws RuntimeException;

    /**
     * 检查部门名称是否存在
     * @param deptName 部门名称
     * @return 是否存在
     */
    boolean existsByDeptName(String deptName);

    /**
     * 根据部门名称查找
     * @param deptName 部门名称
     * @return 部门实体对象,如不存在返回null
     */
    Dept findByDeptName(String deptName);
}
