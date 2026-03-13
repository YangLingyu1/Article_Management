package com.lingyu.mapper;

import com.lingyu.pojo.Article;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ArticleMapper {

    @Insert("insert into Article(title,content,cover_img,state,category_id,create_user,create_time,update_time)" +
            "values(#{title},#{content},#{coverImg},#{state},#{categoryId},#{createUser},#{createTime},#{updateTime})")
    void add(Article article);

    // 动态 SQL
    List<Article> list(Integer userId, Integer categoryId, String state);

    @Update("update article set title=#{title},content=#{content},cover_img=#{coverImg},state=#{state},category_id=#{categoryId},create_user=#{createUser},update_time=#{updateTime} where id=#{id}")
    void update(Article article);

    @Select("select * from article where id=#{id}")
    Article getDetail(Integer id);

    @Delete("delete from article where id=#{id}")
    void del(Integer id);
}