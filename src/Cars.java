import java.util.*;

public class Cars {
    public static void main(String[] args) {
        String[] CarArr = { "Toyota Camry", "BMW X5", "Tesla Model S", "Audi A6", "BMW X5", "Tesla Model 3", "Toyota Camry", "Mercedes C200" };
        List<String> carlist = new ArrayList<>(Arrays.asList(CarArr));
        Set<String> uniqSet = new HashSet<>(carlist);
        List<String> processedList = new ArrayList<>(uniqSet);

        for (int i = 0; i < processedList.size(); i++) {
            if (processedList.get(i).contains("Tesla")) {
                processedList.set(i, "ELECTRO_CAR");
            }
        }

        processedList.sort(Collections.reverseOrder());


        System.out.println("Вывод массива: ");
        for (String model : processedList) {
            System.out.println(model);
        }

        Set<String> finalSet = new HashSet<>(processedList);

        System.out.println("Сохранено в Set: ");
        System.out.println(finalSet);
    }
}
