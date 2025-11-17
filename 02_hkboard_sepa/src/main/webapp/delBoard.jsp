<%@page import="com.hk.board.dtos.HkDto"%>
<%@page import="com.hk.board.daos.HkDao"%>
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
	HkDto dto=new HkDto();
	boolean isS=dao.deleteBoard(seq);
	
	if(isS) {
		response.sendRedirect("boardlist.jsp");
	}
	else {
		response.sendRedirect("error.jsp");
	}
%>

<body>

</body>
</html>