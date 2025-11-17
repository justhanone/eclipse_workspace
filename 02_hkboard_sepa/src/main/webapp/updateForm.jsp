<%@page import="java.util.List"%>
<%@page import="com.hk.board.daos.HkDao"%>
<%@page import="com.hk.board.dtos.HkDto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%request.setCharacterEncoding("utf-8"); %>
<%response.setContentType("text/html;charset=UTF-8"); %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>

<%
	String sseq=request.getParameter("seq");
	int seq=Integer.parseInt(sseq);

	HkDao dao=new HkDao();
	HkDto dto=dao.getBoard(seq); //dto를 내가 원하는 seq의 내용으로 만듦.
%>

<body>
<h1>수정 폼</h1>
<form action="update.jsp" method="post">
<table border="1">	
	<tr>
		<th>번호</th>
		<td><textarea name="seq" readonly="readonly"><%=dto.getSeq()%></textarea>
		</td>
	</tr>
		
	<tr>
		<th>작성자(ID)</th>
		<td><textarea name="id" readonly="readonly"><%=dto.getId()%></textarea>
		</td>
	</tr>
		
	<tr>
		<th>글 제목</th>
		<td><textarea name="title" required="required"><%=dto.getTitle()%></textarea></td>
	</tr>
		
	<tr>
		<th>글 내용</th>
		<td><textarea rows="10" cols="60" name="content"><%=dto.getContent()%>
		</textarea></td>
	</tr>
		
	<tr>
		<th>작성 날짜</th>
		<td><textarea name="regdate"><%=dto.getRegDate()%>></textarea></td>
	</tr>
	
	<tr>
		<td colspan="2">
		<input type="submit" value="수정 완료" />
		<input type="button" value="이전으로 돌아가기" onclick="location.href='boarddetail.jsp?seq=<%=dto.getSeq()%>'"/>
		<input type="button" value="목록으로 돌아가기" onclick="location.href='boardlist.jsp'"/>
		</td>
	</tr>
</table>
</form>
</body>
</html>