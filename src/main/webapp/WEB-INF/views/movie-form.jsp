<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Movie</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/app.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/nav.jspf" %>

    <section class="card">
        <h2>Add Movie</h2>
        <form:form method="post"
                   action="${pageContext.request.contextPath}/movies"
                   modelAttribute="movie"
                   cssClass="form-grid">
            <div class="field">
                <label for="title">Title</label>
                <form:input path="title" id="title"/>
                <form:errors path="title" cssClass="error"/>
            </div>

            <div class="field">
                <label for="episodes">Episodes / Count</label>
                <form:input path="episodes" id="episodes"/>
                <form:errors path="episodes" cssClass="error"/>
            </div>

            <div class="field">
                <label for="releaseDate">Release Date (YYYY-MM-DD)</label>
                <form:input path="releaseDate" id="releaseDate" placeholder="2007-05-12"/>
                <form:errors path="releaseDate" cssClass="error"/>
            </div>

            <div class="field">
                <label for="genre">Genre</label>
                <form:input path="genre" id="genre"/>
            </div>

            <div class="field">
                <label for="director">Director</label>
                <form:input path="director" id="director"/>
            </div>

            <div class="field">
                <label for="synopsis">Synopsis</label>
                <form:textarea path="synopsis" id="synopsis" rows="3"/>
            </div>

            <div>
                <button type="submit" class="btn">Save Movie</button>
            </div>
        </form:form>
    </section>
</div>
</body>
</html>