package com.gdg.spring_study.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gdg.spring_study.domain.Comment;
import com.gdg.spring_study.domain.Post;

public interface CommentRepository extends JpaRepository<Comment, Long> {
	List<Comment> findAllByPost(Post post);
}