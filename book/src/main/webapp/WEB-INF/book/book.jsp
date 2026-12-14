<%@ page contentType = "text/html; charset=UTF-8" pageEncoding = "UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri = "jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri = "jakarta.tags.fmt" %>
<%@ taglib prefix = "fn" uri = "jakarta.tags.functions" %>

<c:if test="${empty book}">
    <p>조회할 도서가 없습니다</p>
</c:if>
<c:if test="${not empty book}">
    <h1>도서 정보</h1>
    <p>도서 번호 : ${book.bookNumber}</p>
    <p>도서 제목: ${book.name}</p>
    <p>저자 : ${book.author}</p>
    <p>출판사 : ${book.publisher}</p>
    <p>도서 가격 : <fmt:formatNumber value="${book.price}" pattern="#,##0" /></p>
    <p><a href="<c:url value='/book/List'/>">목록으로 돌아가기</a></p>
</c:if>
        
    
