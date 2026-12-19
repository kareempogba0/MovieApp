<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Kareem'sMovieApp - Home</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/app.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/nav.jspf" %>

    <section class="card">
        <h2><c:out value="${welcomeMessage}"/></h2>
        <h3>Featured Movies</h3>
        <ul class="movie-list">
            <c:forEach var="movie" items="${featuredMovies}">
                <li class="movie-item">
                    <a href="${pageContext.request.contextPath}/movies/${movie.id}">
                        <c:out value="${movie.title}"/>
                    </a>
                    <span class="badge">
                        <c:out value="${movie.releaseDate}"/> &middot; <c:out value="${movie.genre}"/>
                    </span>
                </li>
            </c:forEach>
        </ul>
    </section>
</div>
</body>
</html>