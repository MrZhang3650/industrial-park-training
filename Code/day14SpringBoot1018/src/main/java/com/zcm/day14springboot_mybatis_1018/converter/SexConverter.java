package com.zcm.day14springboot_mybatis_1018.converter;

import com.zcm.day14springboot_mybatis_1018.entity.Employee;
import jakarta.persistence.AttributeConverter;

import java.util.stream.Stream;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： ZhangChenMing
 * @date： 周六 2025-10-18
 * @description：
 * @modifiedBy：
 * @version:
 */
public class SexConverter implements AttributeConverter<Employee.Sex, String> {
    @Override
    public String convertToDatabaseColumn(Employee.Sex sex) {
        return sex == null ? null : sex.getValue();
    }

    @Override
    public Employee.Sex convertToEntityAttribute(String s) {
        return s == null ? null : Stream.of(Employee.Sex.values())
                .filter(s1 -> s1.getValue().equals(s))
                .findFirst()
                .orElse(null);
    }
}
