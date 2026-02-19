import java.util.Objects;

public class Car1 {
    String vin;
    String model;
    String manufacturer;
    int year;
    int mileage;
    double price;

    public Car1(String vin, String model, String manufacturer, int year, int mileage, double price) {
        this.vin = vin;
        this.model = model;
        this.manufacturer = manufacturer;
        this.year = year;
        this.mileage = mileage;
        this.price = price;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getMileage() {
        return mileage;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("%s %s, Year: %d, Mileage: %d km, Price: $%.2f",
                manufacturer, model, year, mileage, price);
    }
}

