package com.geulflearn.domain.member.member.service;

import com.geulflearn.domain.member.member.entity.Member;
import com.geulflearn.domain.member.member.repository.MemberRepository;
import com.geulflearn.global.exception.DomainException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;

    public long count() {
        return memberRepository.count();
    }

    public Member join(String username, String password, String nickname) {
        memberRepository.findByUsername(username).ifPresent(member -> {
            throw new DomainException("409-1", "이미 존재하는 회원입니다.");
        });
        Member member = new Member(username, password, nickname);

        return memberRepository.save(member);
    }
}
