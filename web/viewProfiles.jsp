<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Saved Profiles</title>
    <link rel="stylesheet" href="<c:url value='/style.css'/>">
</head>
<body>
    <main class="container profile-list">
        <h1>Saved Profiles</h1>
        <form action="<c:url value='/ProfileServlet'/>" method="get">
            <label for="search">Search by Student ID or Name</label>
            <input id="search" name="search" type="search" maxlength="100"
                   value="<c:out value='${requestScope.search}'/>">
            <div class="actions">
                <button type="submit">Search</button>
                <a href="<c:url value='/ProfileServlet'/>">Show All</a>
                <a href="<c:url value='/index.html'/>">Add a Profile</a>
            </div>
        </form>

        <c:choose>
            <c:when test="${empty requestScope.profiles}">
                <p>
                    <c:choose>
                        <c:when test="${empty requestScope.search}">No profiles have been saved yet.</c:when>
                        <c:otherwise>No profiles match your search.</c:otherwise>
                    </c:choose>
                </p>
            </c:when>
            <c:otherwise>
                <div class="profile-grid">
                    <c:forEach var="profile" items="${requestScope.profiles}">
                        <article class="profile-card">
                            <h2><c:out value="${profile.name}"/></h2>
                            <dl>
                                <dt>Student ID</dt>
                                <dd><c:out value="${profile.studentID}"/></dd>
                                <dt>Programme</dt>
                                <dd><c:out value="${profile.programme}"/></dd>
                                <dt>Email</dt>
                                <dd><c:out value="${profile.email}"/></dd>
                                <dt>Hobbies</dt>
                                <dd><c:out value="${profile.hobbies}"/></dd>
                                <dt>Short Self-Introduction</dt>
                                <dd class="introduction"><c:out value="${profile.introduction}"/></dd>
                            </dl>
                        </article>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>
    </main>
</body>
</html>
