<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title><c:out value="${movie.title}"/></title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/app.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/nav.jspf" %>

    <article class="card">
        <h2><c:out value="${movie.title}"/></h2>
        <div class="meta-row">
            <span class="badge">Release: <c:out value="${movie.releaseDate}"/></span>
            <span class="badge">Episodes: <c:out value="${movie.episodes}"/></span>
            <span class="badge">Genre: <c:out value="${movie.genre}"/></span>
            <span class="badge">Director: <c:out value="${movie.director}"/></span>
        </div>
        <p><c:out value="${movie.synopsis}"/></p>
        <a class="btn" href="${pageContext.request.contextPath}/movies">Back to Movies</a>
    </article>
</div>
</body>
</html>