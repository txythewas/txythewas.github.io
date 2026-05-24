package com.myspbp.repository;

import com.myspbp.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    // 按内容模糊查询
    List<Note> findByContentContaining(String keyword);

    // 按创建时间倒序查询所有
    List<Note> findAllByOrderByCreateTimeDesc();
}
