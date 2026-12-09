package com.jkweilai.demo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("product")
public class Product {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String name;
    private BigDecimal price;
    private Integer stock;

    // 前提是数据库建表的时候，该字段确实指定了默认值。
    @TableField(fill = FieldFill.INSERT) // 执行insert操作时自动填充
    private Date createTime;

    // 前提是数据库建表的时候，该字段确实指定了默认值。
    @TableField(fill = FieldFill.INSERT_UPDATE) // 执行insert和update操作时自动填充
    private Date updateTime;

    @TableLogic
    private Integer deleted;
}
