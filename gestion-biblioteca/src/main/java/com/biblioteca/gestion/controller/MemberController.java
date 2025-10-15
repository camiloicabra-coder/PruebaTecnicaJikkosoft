package com.biblioteca.gestion.controller;

import com.biblioteca.gestion.dto.MemberRequest;
import com.biblioteca.gestion.entity.Member;
import com.biblioteca.gestion.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;
    public MemberController(MemberService memberService) { this.memberService = memberService; }

    @GetMapping
    public List<Member> list() {
        return memberService.findAll();
    }

    @GetMapping("/{id}")
    public Member get(@PathVariable Long id) {
        return memberService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Member> create(@Valid @RequestBody MemberRequest req) {
        Member m = new Member();
        m.setFullName(req.getFullName());
        m.setEmail(req.getEmail());
        m.setPhone(req.getPhone());
        m.setActive(req.getActive() == null ? true : req.getActive());
        Member saved = memberService.create(m);
        return ResponseEntity.status(201).body(saved);
    }

    @PutMapping("/{id}")
    public Member update(@PathVariable Long id, @Valid @RequestBody MemberRequest req) {
        Member payload = new Member();
        payload.setFullName(req.getFullName());
        payload.setEmail(req.getEmail());
        payload.setPhone(req.getPhone());
        payload.setActive(req.getActive() == null ? true : req.getActive());
        return memberService.update(id, payload);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        memberService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
