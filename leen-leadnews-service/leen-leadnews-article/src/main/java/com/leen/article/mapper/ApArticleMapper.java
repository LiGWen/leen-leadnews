package com.leen.article.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.leen.model.article.dtos.ArticleHomeDto;
import com.leen.model.article.pojos.ApArticle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author Leen
 * @date 2025-12-29 12:22:21
 */
@Mapper
public interface ApArticleMapper extends BaseMapper<ApArticle> {

    public List<ApArticle> loadArticleList(@Param("dto") ArticleHomeDto dto, @Param("type") Short type);

}
