package com.example.Blog.Service;

import com.example.Blog.Entity.Comment;
import org.springframework.stereotype.Service;

import java.util.List;


public interface CommentService {
    Comment createComment(Comment comment);

    List<Comment> getAllComments();

    Comment getCommentById(Integer id);

    Comment updateComment(Integer id, Comment updatedComment);

    boolean deleteComment(Integer id);
}
