package week_1.Test;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class CarRentalShop {
    public static void main(String[] args) {
        Car v1 = new Car("GLS", "350", null, "gj-183", "xyz", true);
        Car v2 = new Car("GLA", "300", null, "gj-193", "xaz", true);
        Car v3 = new Car("GLB", "250", null, "gj-100", "xaz", false);

        List<Car> l1 = new ArrayList<>();
        l1.add(v1);
        l1.add(v2);
        l1.add(v3);

        Collections.sort(l1);
    } 
}
