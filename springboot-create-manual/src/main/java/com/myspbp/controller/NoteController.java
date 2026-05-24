package com.myspbp.controller;

import com.myspbp.entity.Note;
import com.myspbp.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    // 获取所有笔记
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllNotes() {
        Map<String, Object> response = new HashMap<>();
        List<Note> notes = noteService.findAll();

        response.put("success", true);
        response.put("total", notes.size());
        response.put("notes", notes);

        return ResponseEntity.ok(response);
    }

    // 搜索笔记
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchNotes(@RequestParam(required = false) String keyword) {
        Map<String, Object> response = new HashMap<>();
        List<Note> notes = noteService.searchNotes(keyword);

        response.put("success", true);
        response.put("keyword", keyword);
        response.put("total", notes.size());
        response.put("notes", notes);

        return ResponseEntity.ok(response);
    }

    // 根据ID获取笔记
    @GetMapping("/{id}")
    public ResponseEntity<?> getNoteById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        return noteService.findById(id)
                .map(note -> {
                    response.put("success", true);
                    response.put("note", note);
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.put("success", false);
                    response.put("message", "笔记不存在");
                    return ResponseEntity.status(404).body(response);
                });
    }

    // 添加笔记
    @PostMapping
    public ResponseEntity<Map<String, Object>> addNote(@RequestBody Map<String, String> request) {
        String content = request.get("content");
        Map<String, Object> response = new HashMap<>();

        if (content == null || content.trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "内容不能为空");
            return ResponseEntity.badRequest().body(response);
        }

        try {
            Note note = noteService.addNote(content);
            response.put("success", true);
            response.put("message", "笔记添加成功");
            response.put("note", note);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "添加失败：" + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    // 更新笔记
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateNote(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {
        String content = request.get("content");
        Map<String, Object> response = new HashMap<>();

        if (content == null || content.trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "内容不能为空");
            return ResponseEntity.badRequest().body(response);
        }

        try {
            Note note = noteService.updateNote(id, content);
            response.put("success", true);
            response.put("message", "笔记更新成功");
            response.put("note", note);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // 删除笔记
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteNote(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        try {
            noteService.deleteNote(id);
            response.put("success", true);
            response.put("message", "笔记删除成功");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "删除失败：" + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
