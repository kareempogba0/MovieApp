<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>About <c:out value="${appName}"/></title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/app.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/nav.jspf" %>

    <section class="card">
        <h2>About <c:out value="${appName}"/></h2>
        <p>
            <c:out value="${appName}"/> is a static info page served via
            <code>HttpRequestHandler</code> in plain Spring MVC.
        </p>
        <div class="meta-row">
            <span class="badge">Spring MVC</span>
            <span class="badge">Jakarta EE / JSP</span>
            <span class="badge">Tomcat 10.1</span>
        </div>
    </section>
</div>
</body>
</html>