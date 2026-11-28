<%-- 
    Document   : shopping
    Created on : Oct 8, 2026, 7:57:13 AM
    Author     : anhho
--%>

<%@page import="java.util.List"%>
<%@page import="fa26.product.ProductDTO"%>
<%@page import="fa26.user.UserDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Khoi Store</title>
    </head>
    <body>
        <%
            UserDTO loginUser = (UserDTO) session.getAttribute("LOGIN_USER");
            if (loginUser == null || !"US".equals(loginUser.getRoleID())) {
                response.sendRedirect("login.jsp");
                return;
            }
        %>
        <h1>Welcome to my store !</h1>
        <form action="MainController" method="POST">
            Product: <select name="cmbProduct">
                <%
                    List<ProductDTO> listProduct = (List<ProductDTO>) request.getAttribute("LIST_PRODUCT");
                    if (listProduct != null) {
                        for (ProductDTO p : listProduct) {
                %>
                <option value="<%= p.getId()%>|<%= p.getName()%>|<%= p.getPrice()%>">
                    <%= p.getName()%> - <%= p.getPrice()%>$ (còn <%= p.getQuantity()%>)
                </option>
                <%
                        }
                    }
                %>
            </select>
            <select name="quantity">
                <option value="1">1</option>
                <option value="2">2</option>
                <option value="3">3</option>
                <option value="4">4</option>
                <option value="5">5</option>
                <option value="10">10</option>
            </select>
            <input type="submit" name="action" value="Add"/>
            <input type="submit" name="action" value="View"/>
        </form>
        <%
            String responseMessage = (String) request.getAttribute("RESPONSE_MESSAGE");
            if (responseMessage == null) responseMessage = "";
        %>
        <%= responseMessage%>
    </body>
</html>