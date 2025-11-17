package com.hk.board.dtos;

import java.io.Serializable;
import java.sql.Date;

//DTO: 테이터를 저장해서 전달할 때 사용하는 객체
public class HkDto implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Override
	public String toString() {
		return "HkDto [seq=" + seq + ", id=" + id + ", title=" + title + ", "
				+ "content=" + content + ", regDate=" + regDate;
	}
	
	//은닉화
	private int seq;
	private String id;
	private String title;
	private String content;
	private Date regDate;
	
	public HkDto() {
		
	}
	
	//생성자 오버로딩: 객체 생성할 때 초기화도 바로 하고 싶을 경우
	public HkDto(int seq, String id, String title, String content, Date regDate) {
		super();
		this.seq=seq;
		this.id=id;
		this.title=title;
		this.content=content;
		this.regDate=regDate;
	}
	
	//id,title,content만 필요한 경우가 있어서 오버로딩 통해서 만듦
	public HkDto(String id, String title, String content) {
		super();
		this.id = id;
		this.title = title;
		this.content = content;
	}
	
	public HkDto(String content) {
		super();
		this.content = content;
	}

	public int getSeq() {
		return seq;
	}

	public void setSeq(int seq) {
		this.seq = seq;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Date getRegDate() {
		return regDate;
	}

	public void setRegDate(Date regDate) {
		this.regDate = regDate;
	}
}