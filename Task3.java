import java.util.ArrayList;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        animals.add("Шиншилла");
        animals.add("Крокодил");
        animals.add("Лев");
        animals.add("Медведь");
        animals.add("Слон");

        while(true){
            System.out.println("0. Выход из программы");
            System.out.println("1. Показать список всех животных в зоопарке.");
            System.out.println("2. Добавить животное в список");
            System.out.println("3. Удалить животное из списка.");
            System.out.println("4. Очистить список.");
            System.out.println("5. Проверить, есть ли в зоопарке указанное пользователем животное.");
            int num = scanner.nextInt();
            scanner.nextLine();

            if (num == 0) {
                System.out.println("До свидания!");
                break;
            }

            if (num == 1) {
                if (!animals.isEmpty()) {
                    for (String animal : animals){
                        System.out.println(animal);
                    }
                }
                else{
                    System.out.println("Список пуст.");
                }
            }
            if (num == 2) {
                System.out.println("Введите название животного: ");
                String nameanimal = scanner.nextLine();
                animals.add(nameanimal);
                System.out.println("Животное " + nameanimal + " добавлено.");
            }
            if (num == 3) {
                if (!animals.isEmpty()){
                    System.out.println("Введите название животного, которого хотите удалить: ");
                    String deleteanimal = scanner.nextLine();
                    animals.remove(deleteanimal);
                }
                else{
                    System.out.println("Список пуст.");
                }
            }
            if (num == 4) {
                if (!animals.isEmpty()){
                    animals.clear();
                    System.out.println("Список очищен.");
                }
                else{
                    System.out.println("Список пуст.");
                }
            }
            if (num == 5) {
                System.out.println("Введите название животного: ");
                String checkanimal = scanner.nextLine();
                if (animals.contains(checkanimal)) {
                    System.out.println("Животное " + checkanimal +" есть в зоопарке.");
                }
                else {
                    System.out.println("Животного " + checkanimal +" нет в зоопарке.");
                }
            }
        }
    }
}