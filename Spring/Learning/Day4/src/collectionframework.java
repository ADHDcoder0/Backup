import java.util.ArrayList;
import java.util.List;

class Car {
        String brand ;
        Car(String brand){
            this.brand = brand;
        }
}
public class collectionframework {
    public static void main(String[] args) {
        List<String> users = new ArrayList<>();
        users.add("Alice");
        users.add("Bob");
        users.add("Carl");
      //  users.add(1);
        users.add("Alice");
        System.out.println("All users");
        for (String user : users) {
            System.out.println(user);
        }
        System.out.println("Eleme6nt using Index "+users.get(1));

        Car car1 = new Car("BMW");
        Car car2 = new Car("BW");
        Car car3 = new Car("BW");
        Car car4 = new Car("BI");

        List<Car> cars = new ArrayList<>();
        cars.add(car1);
        cars.add(car2);
        cars.add(car3);
        cars.add(car4);
        System.out.println("== All cars == ");
        for (Car car : cars) {
            System.out.println(car.brand);
        }



    }
}