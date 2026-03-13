package com.lingyu.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lingyu.mapper.ArticleMapper;
import com.lingyu.pojo.Article;
import com.lingyu.pojo.PageBean;
import com.lingyu.service.ArticleService;
import com.lingyu.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class ArticleServiceImpl implements ArticleService {
    @Autowired
    private ArticleMapper articleMapper;
    @Override
    public void add(Article article) {
        article.setCreateTime(LocalDateTime.now());
        article.setUpdateTime(LocalDateTime.now());
        Map<String,Object> map=ThreadLocalUtil.get();
        Integer id=(Integer) map.get("id");
        article.setCreateUser(id);
        articleMapper.add(article);
    }

/*    @Override
    public PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state) {
        //1,创建PageBean对象
        PageBean<Article> pb = new PageBean();
        //2.开启分页查询(PageHelper)
        PageHelper.startPage(pageNum, pageSize);
        //3.调用mapper
        Map<String,Object> map=ThreadLocalUtil.get();
        Integer userId = (Integer)map.get("id");
        List<Article> as=articleMapper.list(userId,categoryId,state);

        //Page提供了方法，可以从PageHelper分页查询后，得到的总记录条数和当前页数 将as强转为p
        PageInfo<Article> pageInfo = new PageInfo<>(as);
        //最后将数据填充到PageBean对象中
        pb.setTotal(pageInfo.getTotal());
        pb.setItems(pageInfo.getList());
        return pb;
    }*/
public PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state) {
    PageBean<Article> pb = new PageBean<>();
    // 开启分页查询
    PageHelper.startPage(pageNum, pageSize);
    // 从ThreadLocalUtil获取值并进行非空判断
    Map<String, Object> map = ThreadLocalUtil.get();
    if (map == null) {
        throw new RuntimeException("ThreadLocalUtil获取的值为空");
    }
    Integer userId = (Integer) map.get("id");
    List<Article> as = articleMapper.list(userId, categoryId, state);
    // 使用PageInfo封装分页信息
    PageInfo<Article> pageInfo = new PageInfo<>(as);
    pb.setTotal(pageInfo.getTotal());
    pb.setItems(pageInfo.getList());
    return pb;
}
    @Override
    public void update(Article article) {
        article.setUpdateTime(LocalDateTime.now());
        Map<String,Object> map = ThreadLocalUtil.get();
        Integer id=(Integer) map.get("id");
        article.setCreateUser(id);
        System.out.println(article);
        articleMapper.update(article);
    }

    @Override
    public Article getDetail(Integer id) {
        Article gd = articleMapper.getDetail(id);
        return gd;
    }

    @Override
    public void del(Integer id) {
        articleMapper.del(
                id);
    }
}

