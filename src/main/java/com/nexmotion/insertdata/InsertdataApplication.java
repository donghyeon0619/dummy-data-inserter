package com.nexmotion.insertdata;

import com.nexmotion.insertdata.post.Post;
import com.nexmotion.insertdata.post.PostService;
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
		post.setPosthit(0);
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
