<%@ page contentType = "text/html; charset=UTF-8" pageEncoding = "UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri = "jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri = "jakarta.tags.fmt" %>
<%@ taglib prefix = "fn" uri = "jakarta.tags.functions" %>
<c:url var="newUrl" value="/book/new"></c:url>
<form action="${newUrl}" method="post">
    <p>도서명 : <input name="name" value=""></p>
    <p>${error}</p>
    <p>저자 : <input name="author" value=""></p>
    <p>${error}</p>
    <p>출판사 : <input name="publisher" value=""></p>
    <p>가격 : <input name="price" value=""></p>
    <c:if test = "${not empty number}"><p style="color: red;">${number}</p></c:if>
    <p>도서 설명 : <input name="q"></p>
    <button type="submit">등록</button><p>${errors}</p>
</form>