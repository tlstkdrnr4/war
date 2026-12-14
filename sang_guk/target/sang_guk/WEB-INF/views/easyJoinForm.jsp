<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String userName = request.getParameter("userName");
    String userEmail = request.getParameter("userEmail");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <form action="easy-join" method="post">
        <input name="userName" value="<%= userName == null ? "" : userName %>">
        <input name="userEmail" value="<%= userEmail == null ? "" : userEmail %>">
        <button>가입</button>
    </form>
</body>
</html>