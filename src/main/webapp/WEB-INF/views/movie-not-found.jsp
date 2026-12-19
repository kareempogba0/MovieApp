<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Not Found</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/app.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/nav.jspf" %>

    <section class="card">
        <p class="not-found-code">404</p>
        <h2>Movie Not Found</h2>
        <p><c:out value="${message}"/></p>
        <a class="btn" href="${pageContext.request.contextPath}/movies">Browse Movies</a>
    </section>
</div>
</body>
</html>