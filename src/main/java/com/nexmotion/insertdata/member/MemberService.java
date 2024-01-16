package com.nexmotion.insertdata.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MemberService implements MemberMapper {
    @Autowired
    private MemberMapper memberMapper;

    @Override
    @Transactional(propagation=Propagation.REQUIRED, readOnly=false, rollbackFor=Throwable.class)
    public void insertMember(List<Member> list) throws Exception {
        memberMapper.insertMember(list);
    }
}
