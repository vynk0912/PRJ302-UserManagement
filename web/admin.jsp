<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Administrator Page</title>
    </head>
    <body>
        <c:if test="${sessionScope.LOGIN_USER == null || sessionScope.LOGIN_USER.roleID != 'AD'}">
            <c:redirect url="login.jsp"></c:redirect>
        </c:if>
        <h1>Welcome: ${sessionScope.LOGIN_USER.name}</h1>    
        <c:url var="logoutLink" value="MainController">
            <c:param name="action" value="Logout"></c:param>
        </c:url>
        <a href="${logoutLink}">Logout JSTL</a><br>
        <a href="MainController?action=Logout">Logout</a>
        <form action="MainController" method="POST">
            <input type="submit" name="action" value="Logout"/>
        </form>
        <form action="MainController">
            Search: <input type="text" name="search" value="${param.search}"/>
            <input type="submit" name="action" value="Search"/>
        </form>

        <c:if test="${requestScope.LIST_USER != null}">
            <c:if test="${not empty requestScope.LIST_USER}">
                <table border="1">
                    <thead>
                        <tr>
                            <th>No</th>
                            <th>UID</th>
                            <th>Name</th>
                            <th>Role ID</th>
                            <th>Password</th>
                            <th>Status</th>
                            <th>Delete</th>
                            <th>Update</th>
                            <th>Update Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="user" varStatus="counter" items="${requestScope.LIST_USER}">
                        <form action="MainController" method="POST">
                            <tr>
                                <td>${counter.count}</td>
                                <td>
                                    <input type="text" name="uID" value="${user.uID}" readonly=""/>
                                </td>
                                <td>
                                    <input type="text" name="name" value="${user.name}" required=""/>
                                </td>
                                <td>
                                    <input type="text" name="roleID" value="${user.roleID}" required=""/>
                                </td>
                                <td>${user.password}</td>
                                <td>${user.status}</td>
                                <td>
                                    <c:url var="deleteLink" value="MainController">
                                        <c:param name="action" value="Delete"/>
                                        <c:param name="uID" value="${user.uID}"/>
                                        <c:param name="search" value="${param.search}"/>
                                    </c:url>
                                    <a href="${deleteLink}">Delete</a>
                                </td>
                                <td>
                                    <input type="submit" name="action" value="Update"/>
                                    <input type="hidden" name="search" value="${param.search}"/>
                                </td>
                                <td>
                                    <%
                                        fa26.user.UserDTO u = (fa26.user.UserDTO) pageContext.getAttribute("user");
                                        String searchValue = request.getParameter("search");
                                        if (u != null && u.isStatus()) {
                                    %>
                                    <a href="MainController?action=UpdateStatus&search=<%= searchValue%>&uID=<%= u.getuID()%>">Update Status</a>
                                    <% } else { %>
                                    Inactive
                                    <% }%>
                                </td>

                            </tr>
                        </form>
                    </c:forEach>
                </tbody>
            </table>
            ${requestScope.ERROR_MESSAGE}
        </c:if>
    </c:if>
</body>
</html>