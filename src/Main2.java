import java.util.*;
import java.util.stream.Collectors;

public class Main2 {
    public static void main(String[] args) {

        List<Car1> cars = Arrays.asList(
                new Car1("VIN001", "Camry", "Toyota", 2020, 45000, 22000),
                new Car1("VIN002", "X5", "BMW", 2022, 30000, 48000),
                new Car1("VIN003", "Model S", "Tesla", 2021, 15000, 70000),
                new Car1("VIN004", "A6", "Audi", 2019, 60000, 35000),
                new Car1("VIN005", "C200", "Mercedes", 2020, 40000, 30000),
                new Car1("VIN006", "Corolla", "Toyota", 2018, 55000, 18000)
        );

        List<Car1> lowMileageCars = cars.stream().filter(car -> car.getMileage() < 50000).collect(Collectors.toList());
        System.out.println("Машины с пробегом меньше 50 000 км: ");
        lowMileageCars.forEach(System.out::println);

        List<Car1> sortedByPrice = lowMileageCars.stream().sorted(Comparator.comparingDouble(Car1::getPrice).reversed()).collect(Collectors.toList());
        System.out.println("Отсортировано по цене: ");
        sortedByPrice.forEach(System.out::println);

        System.out.println("Топ-3 самые дорогие машины: ");
        sortedByPrice.stream().limit(3).forEach(System.out::println);

        double avgMileage = cars.stream().mapToInt(Car1::getMileage).average().orElse(0);
        System.out.printf("Средний пробег всех машин: %.2f км%n", avgMileage);

        Map<String, List<Car1>> carsByManufacturer = cars.stream().collect(Collectors.groupingBy(Car1::getManufacturer));
        System.out.println("Машины сгруппированные по производителю: ");
        for (String manufacturer : carsByManufacturer.keySet()) {
            System.out.println(manufacturer + ":");
            carsByManufacturer.get(manufacturer).forEach(car -> System.out.println("  " + car));
        }
    }
}

