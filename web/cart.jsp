<%@page import="fa26.shopping.Cart"%>
<%@page import="fa26.shopping.Product"%>
<%@page import="fa26.user.UserDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Your shopping cart</title>
    </head>
    <body>
        <h1>Your shopping cart:</h1>
        <%
            UserDTO loginUser = (UserDTO) session.getAttribute("LOGIN_USER");
            if (loginUser == null || !"US".equals(loginUser.getRoleID())) {
                response.sendRedirect("login.jsp");
                return;
            }
        %>
        <%
            String message = (String) request.getAttribute("RESPONSE_MESSAGE");
            if (message != null) {
        %>
        <h3 style="color: green;"><%= message%></h3>
        <%
            }
        %>
        <%
            Cart cart = (Cart) session.getAttribute("CART");
            if (cart != null && cart.getCart() != null && !cart.getCart().isEmpty()) {
        %>
        <table border="1">
            <thead>
                <tr>
                    <th>No</th>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Price</th>
                    <th>Quantity</th>
                    <th>Total</th>
                    <th>Remove</th>
                </tr>
            </thead>
            <tbody>
                <%
                    int count = 1;
                    double total = 0;
                    for (Product product : cart.getCart().values()) {
                        total += product.getQuantity() * product.getPrice();
                %>
                <tr>
                    <td><%= count++%></td>
                    <td><%= product.getId()%></td>
                    <td><%= product.getName()%></td>
                    <td><%= product.getPrice()%>$</td>
                    <td>
                        <form action="MainController" method="POST">
                            <input type="hidden" name="id" value="<%= product.getId()%>"/>
                            <input type="number" name="quantity" value="<%= product.getQuantity()%>" required="" min="1"/>
                            <input type="submit" name="action" value="Edit"/>
                        </form>
                    </td>
                    <td><%= product.getQuantity() * product.getPrice()%>$</td>
                    <td>
                        <form action="MainController" method="POST">
                            <input type="hidden" name="id" value="<%= product.getId()%>"/>
                            <input type="submit" name="action" value="Remove"/>
                        </form>
                    </td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
        <h1>Total: <%= total%>$</h1>

        <form action="MainController" method="POST">
            <input type="submit" name="action" value="Checkout"/>
        </form>
        <%
            }
        %>
        <a href="shopping.jsp">Add more</a>
    </body>
</html>

