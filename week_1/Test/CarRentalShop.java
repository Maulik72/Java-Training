// Whole package named Test is part of timed Test task that's why it's names Test
package week_1.Test;

import week_1.Test.rent.Car;
import week_1.Test.rent.Vehicle;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class CarRentalShop {
    public static void main(String[] args) {
        Car v1 = new Car("GLS", "350", null, "gj-183", "xyz");
        Car v2 = new Car("GLA", "300", null, "gj-193", "xaz");
        Car v3 = new Car("GLB", "250", null, "gj-100", "xaz");

        List<Car> l1 = new ArrayList<>();
        l1.add(v1);
        l1.add(v2);
        l1.add(v3);

        Collections.sort(l1);
    } 
}
