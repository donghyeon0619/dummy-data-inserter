package com.nexmotion.insertdata;

import com.nexmotion.insertdata.post.Post;
import com.nexmotion.insertdata.post.PostService;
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


//@SpringBootApplication
/*
public class InsertdataApplication implements CommandLineRunner {

	@Autowired
	private VideoInformService videoInformService;

	@Value("${mysql.dummy}")
	private int dummy;

	@Value("${mysql.repeat}")
	private int repeat;

	public void insertDummyData() throws Exception {
		List<VideoInform> list = new ArrayList<>();

		Random random = new Random();

		for (int i =0; i < dummy; i++){
			VideoInform videoInform = new VideoInform();
			videoInform.setUserid("userid" + random.nextInt());
			videoInform.setTypeuse(1);
			videoInform.setTypesupport(0);
			videoInform.setTypeopened(0);
			videoInform.setTypeofdestroy(0);
			videoInform.setUsername("username" + random.nextInt() + random.nextDouble());
			videoInform.setPurpose("purpose" + random.nextInt() + random.nextDouble());
			videoInform.setManagerid("managerid" + random.nextInt() + random.nextDouble());
			videoInform.setManagername("managername" + random.nextInt() + random.nextDouble());
			videoInform.setRequestername("requestername" + random.nextInt() + random.nextDouble());
			videoInform.setBasisforuse("basisforuse" + random.nextInt() + random.nextDouble());
			videoInform.setTypeofuse("typeofuse" + random.nextInt() + random.nextDouble());
			videoInform.setResult("result" + random.nextInt() + random.nextDouble());
			videoInform.setFilename("filename" + random.nextInt() + random.nextDouble());
			videoInform.setResultprocess("resultprocess" + random.nextInt() + random.nextDouble());
			videoInform.setDestructionprocess("destructionprocess" + random.nextInt() + random.nextDouble());

			list.add(videoInform);
		}
		videoInformService.insertVideoInform(list);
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

}*/
@SpringBootApplication
public class InsertdataApplication implements CommandLineRunner {

	@Autowired
	private PostService postService;

	@Value("${mysql.dummy}")
	private int dummy;

	@Value("${mysql.repeat}")
	private int repeat;

	public void insertDummyData() throws Exception {
		List<Post> list = new ArrayList<>();

		Random random = new Random();

		for (int i =0; i < dummy; i++){
		Post post = new Post();
		post.setBoardcode(1);
		post.setPostauthor("author"+random.nextInt());
		post.setPosttitle("title"+random.nextInt());
		post.setPostcontent("content"+random.nextInt());
		post.setPosthit(random.nextInt());
		post.setPostdeleteyn("N");

		list.add(post);
		}
		postService.insertPost(list);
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
