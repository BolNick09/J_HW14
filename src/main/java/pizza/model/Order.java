package pizza.model;
import java.util.List;

public class Order {
    private String pizza;
    private List<String> toppings;
    private String customPizzaName;
    private String customRecipe;

    private String name;
    private String phone;
    private String email;
    private String address;

    private boolean deliveryAvailable;

    public String getPizza() {
        return pizza;
    }

    public void setPizza(String pizza) {
        this.pizza = pizza;
    }

    public List<String> getToppings() {
        return toppings;
    }

    public void setToppings(List<String> toppings) {
        this.toppings = toppings;
    }

    public String getCustomPizzaName() {
        return customPizzaName;
    }

    public void setCustomPizzaName(String customPizzaName) {
        this.customPizzaName = customPizzaName;
    }

    public String getCustomRecipe() {
        return customRecipe;
    }

    public void setCustomRecipe(String customRecipe) {
        this.customRecipe = customRecipe;
    }

    public String getName() {
        return name;
    }

    public void setName(String customerName) {
        this.name = customerName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String customerPhone) {
        this.phone = customerPhone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String customerEmail) {
        this.email = customerEmail;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String deliveryAddress) {
        this.address = deliveryAddress;
    }

    public boolean isDeliveryAvailable() {
        return deliveryAvailable;
    }

    public void setDeliveryAvailable(boolean deliveryAvailable) {
        this.deliveryAvailable = deliveryAvailable;
    }
}
