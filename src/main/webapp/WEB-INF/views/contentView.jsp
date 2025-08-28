<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>contentView</title>
</head>
<body>
	<h2>게시판</h2>
	<hr>
	
	<h3>제목</h3>
	<span>${boardDto.btitle}</span>
	<br>
	<h4>글쓴이 : ${boardDto.bname} | 조회수 : ${boardDto.bhit} | 작성일 : ${boardDto.bdate}</h4>
	<br>
	<h4>${boardDto.bcontent}</h4>
	<br>
	
	<input type="button" value="글목록" onclick="javascript:window.location.href='boardlist'">
</body>
</html>