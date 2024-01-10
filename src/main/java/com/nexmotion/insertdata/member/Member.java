package com.nexmotion.insertdata.member;

import lombok.Data;

@Data
public class Member {

    private String member_id;
    private String member_email;
    private String member_password;
    private String member_name;
    private String member_auth;
    private String member_expired_yn;
    private String member_lock_yn;
    private String member_enable_yn;
    private String member_credential_lock_yn;

}
