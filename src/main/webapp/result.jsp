<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="ru.example.pizza.model.Order" %>

<%
    Order order = (Order) request.getAttribute("order");
%>

<html>
<head>
    <title>Результат заказа</title>
</head>
<body>

<h2>Результат заказа</h2>

<p><b>Клиент:</b> <%= order.getName() %></p>
<p><b>Пицца:</b> <%= order.getPizza() %></p>

<% if (order.getToppings() != null) { %>
<p><b>Топпинги:</b> <%= order.getToppings() %></p>
<% } %>

<% if (order.getCustomPizzaName() != null && !order.getCustomPizzaName().isEmpty()) { %>
<p><b>Авторская пицца:</b> <%= order.getCustomPizzaName() %></p>
<p><b>Рецепт:</b> <%= order.getCustomRecipe() %></p>
<% } %>

<p><b>Адрес:</b> <%= order.getAddress() %></p>

<% if (order.isDeliveryAvailable()) { %>
    <h3 style="color:green">Доставка возможна ✔</h3>
<% } else { %>
    <h3 style="color:red">Доставка невозможна ✖</h3>
<% } %>

</body>
</html>
