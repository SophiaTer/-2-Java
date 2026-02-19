import java.util.Objects;

public class Car implements Comparable<Car>{
    String vin;
    String model;
    String manufacturer;
    int year;
    int mileage;
    double price;

    public Car(String vin, String model, String manufacturer, int year, int mileage, double price) {
        this.vin = vin;
        this.model = model;
        this.manufacturer = manufacturer;
        this.year = year;
        this.mileage = mileage;
        this.price = price;
    }
    public String getVin() {
        return vin;
    }
    public int getYear() {
        return year;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (getClass() != o.getClass()) {
            return false;
        }
        Car car = (Car) o;
        if (vin == null) {
            return car.vin == null;
        }
        return vin.equals(car.vin);
    }
    @Override
    public int hashCode() {
        return Objects.hash(vin);
    }
    @Override
    public int compareTo(Car other) {
        return Integer.compare(other.year, this.year);
    }
    @Override
    public String toString() {
        return "Car{ " + "VIN= " + vin + ", model= " + model + ", manufacturer= " + manufacturer + ", year= " + year + ", mileage= " + mileage + ", price= " + price + '}';
    }
}
