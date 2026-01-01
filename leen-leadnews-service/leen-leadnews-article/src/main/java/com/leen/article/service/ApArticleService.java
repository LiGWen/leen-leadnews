package com.leen.article.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.leen.model.article.dtos.ArticleHomeDto;
import com.leen.model.article.pojos.ApArticle;
import com.leen.model.common.dtos.ResponseResult;

/**
 * @author Leen
 * @date 2025-12-29 12:24:06
 */
public interface ApArticleService extends IService<ApArticle> {

    /**
     * 根据参数加载文章列表
     * @param loadtype 1为加载更多  2为加载最新
     * @param dto
     * @return
     */
    ResponseResult load(Short loadtype, ArticleHomeDto dto);

}
