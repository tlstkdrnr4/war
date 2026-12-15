<%@ page contentType = "text/html; charset=UTF-8" pageEncoding = "UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri = "jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri = "jakarta.tags.fmt" %>
<%@ taglib prefix = "fn" uri = "jakarta.tags.functions" %>
<form action="<c:url value='/book/upload' />" method="post" enctype="multipart/form-data">
    <input type="file" name="image" accept="image/*">
    <c:if test = "${not empty error}" >
        <p style="color: red;">${error}</p>
    </c:if>
    <button type="submit">전송</button>
</form>