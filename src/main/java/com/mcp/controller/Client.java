package com.mcp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mcp.service.PostService;

@RestController
public class Client {

	private final PostService postService;
	
	public Client () {
		this.postService = new PostService();
	}
	
	@GetMapping("/blog/summary")
	public String getSummary(@RequestParam String post) {
		return postService.getSummary(post);
	}
}
