package com.nexmotion.insertdata.post;

import com.nexmotion.insertdata.videoInform.VideoInform;
import com.nexmotion.insertdata.videoInform.VideoInformMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PostService implements PostMapper{

    @Autowired
    private PostMapper postMapper;

    @Override
    @Transactional(propagation= Propagation.REQUIRED, readOnly=false, rollbackFor=Throwable.class)
    public void insertPost(List<Post> list) throws Exception {
        postMapper.insertPost(list);
    }
}
