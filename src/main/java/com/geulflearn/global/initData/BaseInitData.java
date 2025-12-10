package com.geulflearn.global.initData;

import com.geulflearn.domain.member.member.entity.Member;
import com.geulflearn.domain.member.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class BaseInitData {
    @Lazy
    @Autowired
    private BaseInitData self;
    private final MemberService memberService;

    @Bean
    public ApplicationRunner baseInitDataApplicationRunner() {
        return args -> {
//            log.debug("ApplicationRunner 빈은 스프링에 등록되면 자동으로 실행됩니다.");
            self.work1();
        };
    }
    @Transactional
    public void work1() {
//        log.debug("회원 수 {}", memberService.count());

        if(memberService.count() > 0) return;

        Member systemMember = memberService.join("system", "1234", "시스템");
        Member bankMember = memberService.join("holding", "1234", "홀딩");
        Member adminMember = memberService.join("admin", "1234", "관리자");
        Member user1Member = memberService.join("user1", "1234", "유저1");
        Member user2Member = memberService.join("user2", "1234", "유저2");
        Member user3Member = memberService.join("user3", "1234", "유저3");
    }
}
