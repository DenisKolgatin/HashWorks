import java.util.*;

public class Delivery {
    public static void main(String[] args) {
        Map<Address, Integer> costPerAddress = new HashMap<>();
        costPerAddress.put(new Address("Россия", "Москва"), 100);
        costPerAddress.put(new Address("Россия", "Уфа"), 200);
        costPerAddress.put(new Address("Россия", "Тула"), 300);
        costPerAddress.put(new Address("Беларусь", "Минск"), 400);
        costPerAddress.put(new Address("США", "Нью Йорк"), 1000);
        costPerAddress.put(new Address("Казахстан", "Астана"), 500);

        Scanner scanner = new Scanner(System.in);
        int total = 0;
        Set<String> countries = new HashSet<>();
        while (true) {
            System.out.println("Заполнение нового заказа");
            System.out.println("Введите страну");
            String country = scanner.nextLine();
            if (country.equals("end")) {
                break;
            }
            System.out.println("Введите город");
            String city = scanner.nextLine();

            System.out.println("Введите вес (кг)");
            int weight = Integer.parseInt(scanner.nextLine());

            Address address = new Address(country, city);
            if (costPerAddress.containsKey(address)) {
                int price = costPerAddress.get(address);
                total += price;
                countries.add(country);

                System.out.printf("Стоимость доставки составик: %d руб.\n", price);
                System.out.printf("Общая стоимость всех доставок: %d руб.\n", total);
                System.out.printf("Количество обслуженных стран: %d.\n", countries.size());
            } else {
                System.out.println("Доставок нет");
            }
        }
    }
}
