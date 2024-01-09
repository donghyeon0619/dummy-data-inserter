package com.nexmotion.insertdata.videoInform;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VideoInformService implements VideoInformMapper{
  @Autowired
  private VideoInformMapper videoInformMapper;

  @Override
  @Transactional(propagation=Propagation.REQUIRED, readOnly=false, rollbackFor=Throwable.class)
  public void insertVideoInform(List<VideoInform> list) throws Exception {
    videoInformMapper.insertVideoInform(list);
  }
}
