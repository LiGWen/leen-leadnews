package com.leen.freemarker.entity;

import lombok.Data;

import java.util.Date;

/**
 * @author Leen
 * @date 2025-12-29 13:08:49
 */
@Data
public class Student {
    private String name;//姓名
    private int age;//年龄
    private Date birthday;//生日
    private Float money;//钱包
}
