package com.zcm.day14springboot_mybatis_1018.dao;

import com.zcm.day14springboot_mybatis_1018.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * 员工数据访问接口
 * 继承JpaRepository获得基本的CRUD操作能力
 * 使用@Repository注解标记为数据访问组件
 * @author： ZhangChenMing
 * @date： 周六 2025-10-18
 * @description：
 * @modifiedBy：
 * @version:
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    /**
     * 根据身份证号检查员工是否存在
     * @param idCard 身份证号
     * @return 是否存在该省份证号的记录
     */
    boolean existsByIdCard(String idCard);

    /**
     * 根据手机号检查员工是否存在
     * @param phone 手机号
     * @return 是否存在该手机号的记录
     */
    boolean existsByPhone(String phone);

    /**
     * 根据身份证号查员工
     * @param idCard 身份证号
     */
    Employee findByIdCard(String idCard);

    /**
     * 根据手机号查员工
     * @param phone 手机号
     * @return 员工对象
     */
    Employee findByPhone(String phone);

    /**
     * 根据部门ID统计员工数量
     * @param deptId 部门ID
     * @return 该部门下的员工数量
     */
    long countByDeptId(Long deptId);

    /**
     * 根据部门ID查找员工列表
     * @param deptId 部门ID
     * @return 该部门下的员工列表
     */
    List<Employee> findByDeptId(Long deptId);

    /**
     * 根据部门ID分页查询员工列表
     * @param deptId 部门ID
     * @param pageable 分页参数
     * @return 分页的员工数据
     */
    Page<Employee> findByDeptId(Long deptId, Pageable pageable);

    /**
     * 根据姓名模糊查询员工列表
     * @param name 员工姓名
     * @return 员工数据
     */
    List<Employee> findByNameContainingIgnoreCase(String name);

    /**
     * 根据姓名和部门ID查询员工
     * @param name 员工姓名
     * @param deptId 部门ID
     * @return 匹配的员工列表
     */
    List<Employee> findByNameAndDeptId(String name, Long deptId);

    /**
     * 使用JPQL查询获取部门下的员工数量统计
     * @param deptId 部门ID
     * @return 员工数量
     */
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.department.id = :deptId")
    long countEmployeesByDept(@Param("deptId") Long deptId);

    /**
     * 使用原生SQL查询获取员工详细信息（包含部门信息）
     * @param employeeId 员工ID
     * @return 包含员工和部门信息的对象数组
     */
    @Query(value = "SELECT e.*, d.dept_name FROM t_employee e " +
            "LEFT JOIN t_dept d ON e.dept_id = d.id " +
            "WHERE e.id = :employeeId", nativeQuery = true)
    List<Object[]> findEmployeeWithDeptInfo(@Param("employeeId") Long employeeId);

    /**
     * 检查除指定ID外的身份证号是否存在（用于更新操作）
     * @param idCard 身份证号
     * @param id 要排除的员工ID
     * @return 是否存在重复的身份证号
     */
    @Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END " +
            "FROM Employee e WHERE e.idCard = :idCard AND e.id != :id")
    boolean existsByIdCardAndIdNot(@Param("idCard") String idCard, @Param("id") Long id);

    /**
     * 检查除指定ID外的手机号是否存在（用于更新操作）
     * @param phone 手机号
     * @param id 要排除的员工ID
     * @return 是否存在重复的手机号
     */
    @Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END " +
            "FROM Employee e WHERE e.phone = :phone AND e.id != :id")
    boolean existsByPhoneAndIdNot(@Param("phone") String phone, @Param("id") Long id);

    /**
     * 获取所有员工并按创建时间倒序排列
     * @return 按创建时间倒序的员工列表
     */
    List<Employee> findAllByOrderByCreateTimeDesc();

    /**
     * 分页查询所有员工
     * @param pageable 分页参数
     * @return 分页的员工数据
     */
    Page<Employee> findAll(Pageable pageable);

    /**
     * 根据状态查询员工列表
     * @param status 员工状态
     * @return 指定状态的员工列表
     */
    List<Employee> findByStatusOrderByCreateTimeDesc(Integer status);

    /**
     * 统计不同状态的员工数量
     * @param status 员工状态
     * @return 该状态的员工数量
     */
    long countByStatus(Integer status);

}
