package com.inscribe.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inscribe.entity.Comment;
import com.inscribe.entity.Post;

public interface CommentRepository extends JpaRepository<Comment, Integer> {
	
	public List<Comment> findByPost(Post post);
	List<Comment> findCommentsByPostId(Integer postId);
	
}
