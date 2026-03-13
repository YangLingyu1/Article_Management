package com.lingyu.service;

import com.lingyu.pojo.Article;
import com.lingyu.pojo.PageBean;

public interface ArticleService {
    //新增文章
    void add(Article article);

    PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state);

    void update(Article article);

    Article getDetail(Integer id);

    void del(Integer id);
}
