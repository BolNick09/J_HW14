<%@ page contentType="text/html; charset=UTF-8" %>

<html>

<head>
    <title>Заказ пиццы</title>

    <%
        String theme = (String) session.getAttribute("theme");
        if (theme == null) theme = "light";
    %>
    <link rel="stylesheet" href="css/<%=theme%>.css">
</head>
<body>
<h2>Заказ пиццы</h2>

<form method="post" action="order">

    <h3>Выбор пиццы</h3>
    <select name="pizza">
        <option>Маргарита</option>
        <option>Четыре сыра</option>
        <option>Капричоза</option>
        <option>Гавайская</option>
    </select>

    <h3>Топпинги</h3>
    <input type="checkbox" name="toppings" value="Оливки"> Оливки<br>
    <input type="checkbox" name="toppings" value="Каперсы"> Каперсы<br>
    <input type="checkbox" name="toppings" value="Дополнительный сыр"> Доп. сыр<br>

    <h3>Конструктор пиццы</h3>
    Название: <input type="text" name="customPizzaName"><br>
    Рецепт:<br>
    <textarea name="customRecipe" rows="4" cols="40"></textarea>

    <h3>Данные клиента</h3>
    Имя: <input type="text" name="name"><br>
    Телефон: <input type="text" name="phone"><br>
    Email: <input type="email" name="email"><br>
    Адрес доставки: <input type="text" name="address"><br>

    <br>
    <button type="submit">Заказать</button>
</form>

</body>
</html>
