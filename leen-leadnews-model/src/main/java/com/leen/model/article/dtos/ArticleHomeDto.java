package com.leen.model.article.dtos;

import lombok.Data;

import java.util.Date;

/**
 * @author Leen
 * @date 2025-12-29 12:14:41
 */
@Data
public class ArticleHomeDto {

    // 最大时间
    Date maxBehotTime;
    // 最小时间
    Date minBehotTime;
    // 分页size
    Integer size;
    // 频道ID
    String tag;
}
