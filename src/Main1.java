import java.util.*;

public class Main1 {
    public static void main(String[] args) {
        Set<Car> cars = new HashSet<>();
        cars.add(new Car("VIN001", "Camry", "Toyota", 2020, 50000, 20000));
        cars.add(new Car("VIN002", "X5", "BMW", 2022, 30000, 45000));
        cars.add(new Car("VIN001", "Corolla", "Toyota", 2019, 60000, 15000));
        cars.add(new Car("VIN003", "Model S", "Tesla", 2023, 10000, 70000));
        List<Car> sortedCars = new ArrayList<>(cars);
        Collections.sort(sortedCars);

        System.out.println("Размер HashSet: ");
        System.out.println(cars.size());

        System.out.println("Машины в HashSet: ");
        for (Car car : cars) {
            System.out.println(car);
        }

        System.out.println("Отсортировано по году: ");
        for (Car car : sortedCars) {
            System.out.println(car);
        }
    }
}

