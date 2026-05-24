package com.myspbp.service;

import com.myspbp.entity.Note;
import com.myspbp.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    // 查询所有笔记
    public List<Note> findAll() {
        return noteRepository.findAllByOrderByCreateTimeDesc();
    }

    // 根据ID查询笔记
    public Optional<Note> findById(Long id) {
        return noteRepository.findById(id);
    }

    // 搜索笔记（模糊查询）
    public List<Note> searchNotes(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll();
        }
        return noteRepository.findByContentContaining(keyword);
    }

    // 添加笔记
    public Note addNote(String content) {
        Note note = new Note(content);
        return noteRepository.save(note);
    }

    // 更新笔记
    public Note updateNote(Long id, String content) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("笔记不存在"));
        note.setContent(content);
        return noteRepository.save(note);
    }

    // 删除笔记
    public void deleteNote(Long id) {
        if (!noteRepository.existsById(id)) {
            throw new RuntimeException("笔记不存在");
        }
        noteRepository.deleteById(id);
    }
}
