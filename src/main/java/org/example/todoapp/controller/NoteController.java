package org.example.todoapp.controller;

import lombok.RequiredArgsConstructor;
import org.example.todoapp.model.Note;
import org.example.todoapp.service.NoteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/note")
public class NoteController {

    private final NoteService noteService;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("notes", noteService.listAll());
        return "note-list";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam long id) {
        noteService.deleteById(id);
        return "redirect:/note/list";
    }

    @GetMapping("/edit")
    public String edit(@RequestParam(required = false) Long id, Model model) {
        if (id != null) {
            model.addAttribute("note", noteService.getById(id));
        } else {
            model.addAttribute("note", new Note());
        }
        return "note-edit";
    }

    @PostMapping("/edit")
    public String save(@ModelAttribute Note note) {
        if (note.getId() == 0) {
            noteService.add(note);
        } else {
            noteService.update(note);
        }
        return "redirect:/note/list";
    }
}