package com.zcm.day14springboot_mybatis_1018.dao;

import com.zcm.day14springboot_mybatis_1018.entity.Dept;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： ZhangChenMing
 * @date： 周六 2025-10-18
 * @description：
 * @modifiedBy：
 * @version:
 * 部门数据访问接口
 * 继承JpaRepository获得基本的CRUD操作能力
 * 使用@Repository注解标记为数据访问组件
 */
@Repository
public interface DeptRepository extends JpaRepository<Dept,Long>{

    /**
     * 根据部门名称查询部门是否存在
     * Spring Data JPA会根据方法名自动生成SQL语句
     * @param deptName 部门名称
     * @return 是否存在该部门名称记录
     */
    boolean existsByDeptName(String deptName);

    /**
     * 根据部门名称查询部门
     * @param deptName 部门名称
     * @return 部门对象
     */
    List<Dept> findByDeptName(String deptName);

    /**
     * 根据创建时间倒序获取所有部门
     * @return 按创建时间倒序排列的部门列表
     */
    List<Dept> findAllByOrderByCreateTimeDesc();

    /**
     * 根据部门名称模糊查询部门列表
     * @param deptName 部门名称
     * @return 模糊匹配的部门列表
     */
    List<Dept> findByDeptNameContainingIgnoreCase(String deptName);

    /**
     * 使用JPQL查询部门数量
     * @return 部门数量
     */
    @Query("SELECT COUNT(d) FROM Dept d")
    long countAllDepts();

    /**
     * 使用原生SQL查询获取部门及其员工数量
     * @return 部门及其员工数量列表
     */
    @Query(value = "SELECT d.id,d.dept_name,COUNT(e.id) as employee_count " +
            "FROM t_dept d LEFT JOIN t_employee e ON d.id = e.dept_id " +
            "GROUP BY d.id,d.dept_name",nativeQuery = true)
    List<Object[]> findDeptWithEmployeeCount();

    /**
     * 检查除指定ID外的部门名称是否存在（用于更新）
     * @param deptName 部门名称
     * @param id 要排除的部门ID
     * @return 是否存在该部门名称记录
     */
    @Query("SELECT CASE WHEN COUNT(d) > 0 THEN true ELSE false END " +
            "FROM  Dept d WHERE d.deptName = :deptName AND d.id != :id")
    boolean existsByDeptNameAndIdNot(@Param("deptName") String deptName,@Param("id") Long id);

    /**
     * 根据状态查询部门列表
     * @param status 部门状态
     * @return 符合状态条件的部门列表
     */
    List<Dept> findByStatusOrderByCreateTimeDesc(Integer status);
}
