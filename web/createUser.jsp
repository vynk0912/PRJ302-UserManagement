<%-- 
    Document   : createUser
    Created on : Oct 5, 2026, 7:31:29 AM
    Author     : anhho
--%>

<%@page import="fa26.user.UserError"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Create User Page</title>
    </head>
    <body>
        <%
            UserError userError= (UserError) request.getAttribute("USER_ERROR");
            if(userError== null) userError= new UserError();
        %>
        <h1>Create new user</h1>
        <form action="MainController" method="POST">
            UID:<input type="text" name="uID" required=""/><%= userError.getuIDError() %>
            </br>
            Name:<input type="text" name="name" required=""/><%= userError.getNameError()%>
            </br>
            RoleID: <input type="text" name="roleID" value="US" readonly=""/></br>
            Password<input type="password" name="password" required=""/></br>
            Confirm<input type="password" name="confirm" required=""/><%= userError.getConfirmError()%>
            </br>
            <input type="submit" name="action" value="Create"/>
            <input type="reset"  value="Reset"/>
        </form>

    </body>
</html>
