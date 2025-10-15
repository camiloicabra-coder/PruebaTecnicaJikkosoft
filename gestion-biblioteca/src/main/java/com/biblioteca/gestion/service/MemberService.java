package com.biblioteca.gestion.service;

import com.biblioteca.gestion.entity.Member;
import com.biblioteca.gestion.exception.ResourceNotFoundException;
import com.biblioteca.gestion.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    public Member findById(Long id) {
        return memberRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Miembro no encontrado con id " + id));
    }

    @Transactional
    public Member create(Member member) {
        return memberRepository.save(member);
    }

    @Transactional
    public Member update(Long id, Member payload) {
        Member existing = findById(id);
        existing.setFullName(payload.getFullName());
        existing.setEmail(payload.getEmail());
        existing.setPhone(payload.getPhone());
        existing.setActive(payload.isActive());
        return memberRepository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        memberRepository.deleteById(id);
    }
}
