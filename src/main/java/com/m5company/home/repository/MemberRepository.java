package com.m5company.home.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.m5company.home.entity.Member;

public interface MemberRepository extends JpaRepository<Member,Long>{

}
