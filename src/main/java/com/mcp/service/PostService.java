package com.mcp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.mcp.service.PostService.BlogsResponse.Blog.Author;

@Service
public class PostService {

	private final RestClient restClient;
	private final String baseURL = "https://backend.pitada4917.workers.dev";
	private final String token = "";
	
	public PostService() {
		this.restClient = RestClient.builder()
				.baseUrl(baseURL)
				.defaultHeaders(headers -> {
			        headers.set(HttpHeaders.ACCEPT, "application/json, text/plain, */*");
			        headers.set(HttpHeaders.AUTHORIZATION, "Bearer " + token);
			     })
				.build();
	}
	
	@JsonIgnoreProperties(ignoreUnknown = true)
	public record BlogsResponse(
	    @JsonProperty("blogs") List<Blog> blogs
	) {
	    @JsonIgnoreProperties(ignoreUnknown = true)
	    public record Blog(
	        @JsonProperty("content") String content,
	        @JsonProperty("title") String title,
	        @JsonProperty("id") String id,
	        @JsonProperty("date") String date,
	        @JsonProperty("author") Author author
	    ) {
	        @JsonIgnoreProperties(ignoreUnknown = true)
	        public record Author(
	            @JsonProperty("name") String name,
	            @JsonProperty("id") String id
	        ) {}
	    }
	}
	
//	public static void main(String a[]) {
//		PostService pService = new PostService();
//		BlogsResponse response = pService.restClient.get().uri("/api/v1/blog/bulk").retrieve().body(BlogsResponse.class);
//		System.out.println(response);
//	}
	
	
	@Tool(description = "Give summary about a blog post")
	public String getSummary(String post) {
		BlogsResponse response = restClient.get().uri("/api/v1/blog/bulk").retrieve().body(BlogsResponse.class);
		Optional<BlogsResponse.Blog> matchedBlog = response.blogs().stream()
			    .filter(blog -> blog.title().toLowerCase().contains(post.toLowerCase()) 
			                 || blog.content().toLowerCase().contains(post.toLowerCase()))
			    .findFirst();
	
		if (matchedBlog.isPresent()) {
//	        String content = matchedBlog.get().content() + ", Author is: "+matchedBlog.get().author().name() +", Created at: "+matchedBlog.get().date();
//	        System.out.println(matchedBlog.get());
	        return matchedBlog.get().toString();
	    } else {
	        return "Blog post not found for keyword: " + post;
	    }
	}
}
