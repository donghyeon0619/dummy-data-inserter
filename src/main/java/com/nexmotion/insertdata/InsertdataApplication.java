package com.nexmotion.insertdata;

import com.nexmotion.insertdata.member.Member;
import com.nexmotion.insertdata.member.MemberService;
import com.nexmotion.insertdata.videoInform.VideoInform;
import com.nexmotion.insertdata.videoInform.VideoInformService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.util.StopWatch;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@SpringBootApplication
public class InsertdataApplication implements CommandLineRunner {

	@Autowired
	private MemberService memberService;

	@Value("10000")
	private int dummy;

	@Value("10000")
	private int repeat;

	public void insertDummyData() throws Exception {
		List<Member> list = new ArrayList<>();

		Random random = new Random();

		for (int i =0; i < dummy; i++){
			Member member = new Member();
			member.setMember_id("member" + random.nextInt());
			member.setMember_email("member" + random.nextInt() + "@gmail.com");
			member.setMember_password("123123123!");
			member.setMember_name("username" + random.nextInt() + random.nextDouble());
			member.setMember_auth("USER");
			member.setMember_expired_yn("1");
			member.setMember_lock_yn("1");
			member.setMember_enable_yn("1");
			member.setMember_credential_lock_yn("1");

//			member.setPurpose("purpose" + random.nextInt() + random.nextDouble());
//			member.setManagerid("managerid" + random.nextInt() + random.nextDouble());
//			member.setManagername("managername" + random.nextInt() + random.nextDouble());
//			member.setRequestername("requestername" + random.nextInt() + random.nextDouble());
//			member.setBasisforuse("basisforuse" + random.nextInt() + random.nextDouble());
//			member.setTypeofuse("typeofuse" + random.nextInt() + random.nextDouble());
//			member.setResult("result" + random.nextInt() + random.nextDouble());
//			member.setFilename("filename" + random.nextInt() + random.nextDouble());
//			member.setResultprocess("resultprocess" + random.nextInt() + random.nextDouble());
//			member.setDestructionprocess("destructionprocess" + random.nextInt() + random.nextDouble());

			list.add(member);
		}
		memberService.insertMember(list);
	}
	@Override
	public void run(String... args) throws Exception {

		StopWatch stopWatch = new StopWatch();

		stopWatch.start();

		for (int i = 0; i < repeat; i++) {
			insertDummyData();
		}

		stopWatch.stop();
		System.err.println("수행시간 >>>>>>>>" + stopWatch.getTotalTimeSeconds());
	}

	public static void main(String[] args) {

		SpringApplication.run(InsertdataApplication.class, args);
	}

}
