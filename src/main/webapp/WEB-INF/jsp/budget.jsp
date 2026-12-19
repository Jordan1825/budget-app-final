<%--
  Created by IntelliJ IDEA.
  User: jordan
  Date: 12/19/26
  Time: 2:58 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title></title>

  </head>
  <body>
  <h1>Hello ${name}</h1>
  <p>Total income ${user.totalIncome}</p>
  <p>Total assigned ${user.billTotal}</p>
  <p>Left to assign ${user.pendingIncome}</p>

  <form action="/income" method="post">
  <input type="hidden" name="username" value="{$name}">
  <input type="text" name="label" placeholder="category">
  <input type="number" step="0.01" name="amount" placeholder="amount">
  <button type="submit">submit</button>
  </form>
  </body>
</html>
