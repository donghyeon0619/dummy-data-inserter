package com.nexmotion.insertdata.post;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PostMapper {
    public void insertPost(List<Post> list) throws Exception;
}
