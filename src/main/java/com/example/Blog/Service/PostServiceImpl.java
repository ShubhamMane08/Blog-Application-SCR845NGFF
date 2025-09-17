package com.example.Blog.Service;

import com.example.Blog.Entity.Post;
import com.example.Blog.Entity.User;
import com.example.Blog.Repository.PostRepo;
import com.example.Blog.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Service
public class PostServiceImpl implements PostService {
    @Autowired
    PostRepo postRepo;
    @Autowired
    UserRepo userRepo;
    @Override
    public Optional<Post> findById(Integer id) {
        return postRepo.findById(id);
    }

    @Transactional
    @Override
    public Post save(Post post) {
        System.out.println(post);
        Integer authorId =post.getAuthor().getId();

        User author = userRepo.findById(authorId).orElse(null);

        if (author == null) {
            throw new RuntimeException("User not found");
        }

        post.setAuthor(author);
        post.setCreatedAt(LocalDateTime.now());
        post.setUpdatedAt(LocalDateTime.now());

        return postRepo.save(post);
    }
    @Transactional
    @Override
    public List<Post> findAll() {
        return postRepo.findAll();

    }

    public Post updatePost(Integer id, Post postDetails) {
        Optional<Post> optionalPost = postRepo.findById(id);
        if (!optionalPost.isPresent()) {
            throw new ResourceNotFoundException("Post Not Foound with id"+id);
        }

        Post existingPost = optionalPost.get();
        existingPost.setTitle(postDetails.getTitle());
        existingPost.setContent(postDetails.getContent());

        return postRepo.save(existingPost);
    }
    @Transactional
    @Override
    public Boolean delete(Post post) {
        return null;
    }
}
