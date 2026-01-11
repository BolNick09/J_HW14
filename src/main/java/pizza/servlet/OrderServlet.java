package pizza.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pizza.model.Order;
import pizza.service.DeliveryService;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        Order order = new Order();

        order.setPizza(req.getParameter("pizza"));
        order.setCustomPizzaName(req.getParameter("customPizzaName"));
        order.setCustomRecipe(req.getParameter("customRecipe"));

        String[] toppingsArray = req.getParameterValues("toppings");
        if (toppingsArray != null) {
            List<String> toppings = Arrays.asList(toppingsArray);
            order.setToppings(toppings);
        }

        order.setName(req.getParameter("name"));
        order.setPhone(req.getParameter("phone"));
        order.setEmail(req.getParameter("email"));
        order.setAddress(req.getParameter("address"));

        boolean available = DeliveryService.isDeliveryAvailable(order.getAddress());
        order.setDeliveryAvailable(available);

        req.setAttribute("order", order);
        req.getRequestDispatcher("/result.jsp").forward(req, resp);
    }
}
