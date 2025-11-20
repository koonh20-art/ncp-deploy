package com.lgdx.web.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.lgdx.web.entity.MsgMember;

@Mapper
public interface MsgMemberMapper {

	// SQL 구문 삽입 - 회원가입
	@Insert("insert into msg_member values(#{email}, #{pw}, #{tel}, #{address})")
	void join(MsgMember mem);

	// SQL 구문 삽입 - 로그인
	@Select("SELECT * FROM MSG_MEMBER WHERE EMAIL = #{email} AND PW = #{pw}")
	MsgMember login(MsgMember mem);

	// SQL 구문 삽입 - 회원 정보 수정
	@Update("update msg_member set pw=#{pw}, tel=#{tel}, address=#{address} where email=#{email}")
	void update(MsgMember mem);

	// SQL 구문 삽입 - 회원 정보 조회
	// 한 개의 행을 담기위한 타입으로 MsgMember가 필요하고
	// 해당 기능은 전체 회원에 대한 정보를 받아와야 하므로
	// List 자료구조를 활용한다!
	@Select("select * from msg_member")
	List<MsgMember> showMember();

	// SQL 구문 삽입 - 회원 정보 삭제
	@Delete("delete from msg_member where email=#{email}")
	void delete(String email);

	// SQL 구문 삽입 - 회원 가입 이메일 중복 확인
	@Select("select * from msg_member where email=#{email}")
	MsgMember selectByEmail(String email);	

}
