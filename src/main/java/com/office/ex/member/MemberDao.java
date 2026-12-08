package com.office.ex.member;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

//@Component
@Repository	// 이것이 일반적이다 db와 소통하기때문
public class MemberDao {

	public void insertNewMember(MemberDto memberDto) {

		System.out.println("[MemberDao] m_id :" + memberDto.getM_id());
		System.out.println("[MemberDao] m_pw :" + memberDto.getM_pw());
		System.out.println("[MemberDao] m_mail :" + memberDto.getM_mail());
		System.out.println("[MemberDao] m_phone :" + memberDto.getM_phone());
		
	}

	public void searchMemberByMemIdAndMemPw(MemberDto memberDto) {
		
		System.out.println("[MemberDao] m_id :" + memberDto.getM_id());
		System.out.println("[MemberDao] m_pw :" + memberDto.getM_pw());
		
	}

}
