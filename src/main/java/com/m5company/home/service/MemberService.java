package com.m5company.home.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.m5company.home.entity.Member;
import com.m5company.home.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {

	private final MemberRepository memberRepository;
	
	public List<Member> getList(){
		return memberRepository.findAll();
		
	}
	public Member GetMember(Long id) {
		return memberRepository.findById(id).orElse(null);
	}
	public Member create(Member member) {
		return memberRepository.save(member);
		
	}
	public Member update(Long id, Member member) {
		Member oldMember = memberRepository.findById(id).orElse(null);
		if(oldMember==null) {
			return null;
		}
	oldMember.setName(member.getName());
	oldMember.setEmail(member.getEmail());
	oldMember.setAge(member.getAge());
	return memberRepository.save(oldMember);
	}
	public void delete(Long id) {
		memberRepository.deleteById(id);
	}
}
