<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Profile Management</title>
    <link rel="stylesheet" href="<c:url value='/style.css'/>">
</head>
<body>
    <main class="container">
        <h1>Could Not Complete Request</h1>
        <p role="alert"><c:out value="${requestScope.message}"/></p>
        <div class="actions">
            <a class="back-link" href="<c:url value='/index.html'/>">Back to Form</a>
            <a href="<c:url value='/ProfileServlet'/>">View Saved Profiles</a>
        </div>
    </main>
</body>
</html>
