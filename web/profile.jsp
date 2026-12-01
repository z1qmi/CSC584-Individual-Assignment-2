<%-- 
    Document   : profile
    Created on : Nov 6, 2026, 4:18:15 PM
    Author     : ziqmi
--%>

<%@page contentType="text/html; charset=UTF-8"
        pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Profile Saved</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/style.css">
</head>
<body>
    <div class="container">
        <h1>Profile Saved</h1>
        <p class="subtitle">Your details have been saved to the database.</p>
        
        <div class="profile-details">
            <p>
                <strong>Name:</strong>
                <c:out value="${requestScope.profile.name}" />
            </p>

            <p>
                <strong>Student ID:</strong>
                <c:out value="${requestScope.profile.studentID}" />
            </p>

            <p>
                <strong>Programme:</strong>
                <c:out value="${requestScope.profile.programme}" />
            </p>

            <p>
                <strong>Email:</strong>
                <c:out value="${requestScope.profile.email}" />
            </p>

            <p>
                <strong>Hobbies:</strong>
                <c:out value="${requestScope.profile.hobbies}" />
            </p>

            <p>
                <strong>Short Self-Introduction:</strong>
                <span class="introduction"><c:out value="${requestScope.profile.introduction}" /></span>
            </p>
        </div>

        <div class="actions">
            <a href="<c:url value='/index.html'/>" class="back-link">Add Another Profile</a>
            <a href="<c:url value='/ProfileServlet'/>">View Saved Profiles</a>
        </div>
    </div>
</body>
</html>
