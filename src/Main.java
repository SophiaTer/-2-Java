import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int curYear = 2025;
        int[] years = new int[50];
        int totalAge = 0;

        for (int i = 0; i < years.length; i++) {
            years[i] = 2000 + random.nextInt(26);
        }

        System.out.println("Годы выпуска всех машин: ");
        for (int year : years) {
            System.out.println("Машина " + year + " года.");
        }

        System.out.println("Машины, выпущенные после 2015 года: ");
        for (int year : years) {
            if (year > 2015) {
                System.out.println("Машина " + year + " года.");
            }
        }

        for (int year : years) {
            totalAge += (curYear - year);
        }
        double averAge = (double) totalAge / years.length;
        System.out.println("Средний возраст автомобиля: " + averAge + " лет.");

    }
}