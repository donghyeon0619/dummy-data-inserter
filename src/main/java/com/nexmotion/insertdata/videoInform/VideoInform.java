package com.nexmotion.insertdata.videoInform;

import lombok.Data;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class VideoInform {

  private int seqno;
  private String userid;
  private String gvofname;
  private String resultprocess;
  private String destructionprocess;
  private int typeuse;
  private int typesupport;
  private int typeopened;
  private int typeofdestroy;
  private String username;
  private String purpose;
  private String regdate;
  private String startdate;
  private String enddate;
  private String destructstartdate;
  private String destructenddate;
  private String managerid;
  private String managername;
  private String requestername;
  private String basisforuse;
  private String typeofuse;
  private String destroydate;
  private String destructiondate;
  private String result;
  private String filename;
  private String authority;
  private int isadmin;
  private int isvideoinform;
  private int isbase;
  private LocalDate maxdate;
  private String gvofcode;

}
