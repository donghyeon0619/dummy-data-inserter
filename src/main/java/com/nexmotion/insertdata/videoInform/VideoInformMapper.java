package com.nexmotion.insertdata.videoInform;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VideoInformMapper {

  public void insertVideoInform(List<VideoInform> list) throws Exception;
}
