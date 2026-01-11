package pizza.service;

import java.util.List;

public class DeliveryService {

    private static final List<String> AVAILABLE_STREETS = List.of(
            "Ленина",
            "Советская",
            "Мира",
            "Пушкина"
    );

    public static boolean isDeliveryAvailable(String address) {
        if (address == null) return false;

        String lower = address.toLowerCase();
        return AVAILABLE_STREETS.stream()
                .anyMatch(street -> lower.contains(street.toLowerCase()));
    }
}
