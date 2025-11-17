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
	String content=request.getParameter("content");
	String sseq=request.getParameter("seq");
	int seq=Integer.parseInt(sseq);

	HkDto dto=new HkDto();
	dto.setSeq(seq);
	dto.setContent(content);
	//boolean isS=dao.updateBoard(new HkDto(seq,title,content));
	//이거도 가능. 단, HkDtd에 생성자 오버로딩을 할 필요가 있음
	
	HkDao dao=new HkDao();
	boolean isS=dao.updateBoard(dto);
	
	if(isS) {
	%>
		<script type="text/javascript">
		alert("회원정보를 수정했습니다.");
		location.href="boarddetail.jsp?seq=<%=seq%>";
		</script>
	<%
	}
	else { %>
		<h2>게시글 수정에 실패했습니다.</h2>
		<a href="updateForm.jsp?seq=<%=seq%>">수정 폼으로 돌아가기</a>
	<% 
	}

%>

<body>

</body>
</html>