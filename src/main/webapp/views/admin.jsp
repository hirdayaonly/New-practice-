
<%@ page import="com.example.user.model.User" %>
<%
    com.example.user.model.User u = (User) session.getAttribute("user");

    if (u == null || !u.getRole().equals("ADMIN")) {
        response.sendRedirect("../views/login.jsp");
    }
%>

<h1>Welcome Admin: <%= u.getName() %></h1><br>
<form action="../user-auth" method="post">
    <input type="hidden" name="action" value="logout"/>
    <button>Logout</button>
</form>