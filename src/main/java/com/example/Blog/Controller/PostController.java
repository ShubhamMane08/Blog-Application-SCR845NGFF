package com.example.Blog.Controller;

import com.example.Blog.Entity.Post;
import com.example.Blog.Repository.PostRepo;
import com.example.Blog.Service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/posts")
public class PostController {
    @Autowired
    private PostService postService;

    @PostMapping
    public Post createPost(@RequestBody Post post) {
        System.out.println("heeeee");
        System.out.println(post);
        return postService.save(post);
    }
    @GetMapping
    public List<Post> getAllPosts() {
        return postService.findAll();
    }
    @GetMapping("/{id}")
    public Post getPostById(Integer id) {
        Optional<Post> post = postService.findById(id);
        return post.isPresent() ? post.get() : null;
    }
    @PutMapping("/{id}")
    public Post updatePost(Integer id, Post updatedPost) {
        Optional<Post> optionalPost = postService.findById(id);
        if (optionalPost.isPresent()) {
            Post post = optionalPost.get();
            post.setTitle(updatedPost.getTitle());
            post.setContent(updatedPost.getContent());
            post.setUpdatedAt(updatedPost.getUpdatedAt());  // Optionally handle automatically
            return postService.save(post);
        } else {
            return null;
        }
    }
    @DeleteMapping("/{id}")
    public boolean deletePost(Integer id) {
        Optional<Post> optionalPost = postService.findById(id);
        if (optionalPost.isPresent()) {
            postService.delete(optionalPost.get());
            return true;
        } else {
            return false;
        }
    }
}
