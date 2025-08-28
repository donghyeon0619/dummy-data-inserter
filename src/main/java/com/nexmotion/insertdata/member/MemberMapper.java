package com.nexmotion.insertdata.member;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MemberMapper {
    public void insertMember(List<Member> list) throws Exception;
}
