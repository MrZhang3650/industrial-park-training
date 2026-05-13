package com.zcm.day14springboot_mybatis_1018.service.impl;

import com.zcm.day14springboot_mybatis_1018.dao.DeptRepository;
import com.zcm.day14springboot_mybatis_1018.dao.EmployeeRepository;
import com.zcm.day14springboot_mybatis_1018.entity.Dept;
import com.zcm.day14springboot_mybatis_1018.service.DeptService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： ZhangChenMing
 * @date： 周六 2025-10-18
 * @description：
 * @modifiedBy：
 * @version:
 * 部门服务实现类
 * 实现DeptService接口中定义的所有业务方法
 * 使用@Service注解标记为Spring服务组件
 * 使用@Transactional注解管理事务
 */
@Service
@Transactional
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptRepository deptRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    /**
     * 创建新部门
     * 在创建前检查部门名称是否存在
     * @param dept 部门实体对象
     * @return 创建结果
     * @throws RuntimeException 创建失败时抛出异常
     */
    @Override
    public Dept createDept(Dept dept) throws RuntimeException {
        //检查部门名称是否存在
        if(deptRepository.existsByDeptName(dept.getDeptName())){
            throw new RuntimeException("部门名称"+dept.getDeptName()+"已存在");
        }

        //保存部门信息
        return deptRepository.save(dept);
    }

    /**
     * 根据ID查询部门
     * @param id 部门ID
     * @return 部门实体对象
     * @throws RuntimeException 部门不存在时抛出异常
     */
    @Override
    public Dept getDeptById(Long id) throws RuntimeException {
        //使用Optional类来处理可能为空的情况
        Optional<Dept> deptOptional = deptRepository.findById(id);
        if(deptOptional.isPresent()){
            return deptOptional.get();
        }else {
            throw new RuntimeException("部门ID"+id+"不存在");
        }
    }

    /**
     * 获取所有部门列表,按照创建时间倒序
     * @return 部门列表
     */
    @Override
    public List<Dept> getAllDepts() {
        //获取所有部门,按添加时间排序
        return deptRepository.findAllByOrderByCreateTimeDesc();
    }

    /**
     * 更新部门信息,更新前检查部门名称是否冲突
     * @param id 部门ID
     * @param dept 更新的部门实体对象
     * @return 更新结果
     * @throws RuntimeException 更新失败时抛出异常
     */
    @Override
    public Dept updateDept(Long id, Dept dept) throws RuntimeException {
        //检查部门是否存在
        Dept existingDept = getDeptById(id);

        //检查部门名称是否冲突
        if (!existingDept.getDeptName().equals(dept.getDeptName()) &&
            deptRepository.existsByDeptName(dept.getDeptName())) {
                throw new RuntimeException("部门名称"+dept.getDeptName()+"已存在");
        }

        //更新部门信息
        existingDept.setDeptName(dept.getDeptName());

        return deptRepository.save(existingDept);
    }

    /**
     * 删除部门,删除前检查部门下是否有员工
     * @param id 部门ID
     * @throws RuntimeException 删除失败时抛出异常
     */
    @Override
    public void deleteDept(Long id) throws RuntimeException {
        //检查部门是否存在
        Dept existingDept = getDeptById(id);
        //检查部门下是否有员工
        if(employeeRepository.countByDeptId(id) > 0){
            throw new RuntimeException("部门"+existingDept.getDeptName()+"下有员工,无法删除");
        }
    }

    /**
     * 根据部门名称查询部门是否存在
     * @param deptName 部门名称
     * @return 部门是否存在
     */
    @Override
    public boolean existsByDeptName(String deptName) {
        return deptRepository.existsByDeptName(deptName);
    }

    /**
     * 根据部门名称查询部门
     * @param deptName 部门名称
     * @return 部门对象,如果不存在则返回null
     */
    @Override
    public Dept findByDeptName(String deptName) {
        return null;
    }
}
