package com.example.Blog.Service;

import com.example.Blog.Entity.Comment;
import com.example.Blog.Entity.Post;
import com.example.Blog.Entity.User;
import com.example.Blog.Repository.CommentRepo;
import com.example.Blog.Repository.PostRepo;
import com.example.Blog.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CommentServiceImpl implements CommentService{

    @Autowired
    CommentRepo commentRepo;

    @Autowired
    UserService userRepo;

    @Autowired
    PostService postRepo;
    @Override

    @Transactional
    public Comment createComment(Comment comment) {
        System.out.println("commetService....."+ comment);
        User user=userRepo.getUserById( comment.getAuthor().getId()).get();
        System.out.println("got user"+user);
        System.out.println(comment.getPost().getId());
        Post post=postRepo.findById(comment.getPost().getId()).get();
//        System.out.println("got post"+post);
        comment.setCreatedAt(LocalDateTime.now());
        comment.setAuthor(user);
        comment.setPost(post);
//        System.out.println(comment);
       return commentRepo.save(comment);
    }

    @Override
    public List<Comment> getAllComments() {
        return commentRepo.findAll();
    }

    @Override
    public Comment getCommentById(Integer id) {
        return commentRepo.findById(id).get();
    }

    @Transactional
    @Override
    public Comment updateComment(Integer id, Comment updatedComment) {
        Optional<Comment> optionalComment = commentRepo.findById(id);

        if (!optionalComment.isPresent()) {
            throw new ResourceNotFoundException("Comment not found with id " + id);
        }

        Comment existingComment = optionalComment.get();
        existingComment.setContent(updatedComment.getContent());
        // Add any other fields you want to update, e.g., existingComment.setAuthor(updatedComment.getAuthor());

        return commentRepo.save(existingComment);
    }

    @Transactional
    @Override
    public boolean deleteComment(Integer id) {
        try {
            Comment cm = commentRepo.getById(id);
            commentRepo.delete(cm);
            return true;
        }
        catch (Exception e)
        {
            return false;
        }


    }
}
