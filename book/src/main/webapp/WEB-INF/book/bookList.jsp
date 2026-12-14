<%@ page contentType = "text/html; charset=UTF-8" pageEncoding = "UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri = "jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri = "jakarta.tags.fmt" %>
<%@ taglib prefix = "fn" uri = "jakarta.tags.functions" %>

<c:choose>
    <c:when test="${empty result}">
        <p>등록된 도서가 없습니다</p>
    </c:when>
    <c:otherwise>
        <table border="1">
        <tr><th>도서번호</th><th>제목</th><th>저자</th><th>출판사</th><th>가격</th></tr>
        <c:forEach var = "p" items="${result}">
            <tr>
                <td>${p.bookNumber}</td>
                <c:url var="bookUri" value="/book/view"><c:param name="id" value="${p.bookNumber}" /></c:url>
                <td><a href="${bookUri}">${p.name}</a></td>
                <td>${p.author}</td>
                <td>${p.publisher}</td>
                <td><fmt:formatNumber value="${p.price}" pattern="#,##0" /></td>
            </tr>
        </c:forEach>
        </table>
    </c:otherwise>
</c:choose>