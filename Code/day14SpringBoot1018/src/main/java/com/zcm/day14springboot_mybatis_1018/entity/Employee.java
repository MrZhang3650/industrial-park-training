package com.zcm.day14springboot_mybatis_1018.entity;

import com.fasterxml.jackson.annotation.JsonValue;
import com.zcm.day14springboot_mybatis_1018.converter.SexConverter;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： ZhangChenMing
 * @date： 周六 2025-10-18
 * @description：
 * @modifiedBy：
 * @version:
 */
@Entity
@Table(name = "t_employee", uniqueConstraints = {
        @UniqueConstraint(columnNames = "idcard", name = "uk_idcard"),
        @UniqueConstraint(columnNames = "phone", name = "uk_phone")
})
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name; // 员工姓名

    @Column(nullable = false, length = 10)
    @Convert(converter = SexConverter.class) // 使用自定义转换器
    private String sex; // 性别

    @Enumerated(EnumType.STRING)//枚举类型
    @Min(value = 18, message = "年龄不能小于18岁")
    @Column(length = 10)
    private Integer age;

    public enum Sex {
        MALE("男"),
        FEMALE("女");

        // 定义私有变量
        private final String value;

        // 定义构造方法
        Sex(String value) {
            this.value = value;
        }

        @JsonValue// 序列化为value值
        public String getValue() {
            return value;
        }
    }

    @Column(nullable = false, unique = true, length = 18)
    private String idCard; // 身份证号

    @Column(nullable = false, unique = true, length = 11)
    private String phone; // 手机号

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal salary; // 薪资

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createTime; // 入职时间

    @UpdateTimestamp
    private LocalDateTime updateTime; // 最后更新时间

    // 部门关联（多对一关系）
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dept_id", referencedColumnName = "id")
    private Dept dept; // 所属部门

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }


    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public Dept getDept() {
        return dept;
    }

    public void setDept(Dept dept) {
        this.dept = dept;
    }
}
