package com.example.Blog.Service;

import com.example.Blog.Entity.Post;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface PostService {
    public Optional<Post> findById(Integer id);
    public Post save(Post post);
    public List<Post> findAll();
    public Boolean delete(Post post);
    public Post updatePost(Integer id, Post postDetails);
}
