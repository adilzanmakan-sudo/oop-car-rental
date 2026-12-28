public class RentalCarTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        RentalCar car1 = new RentalCar("Lexus", "Rx350", 2007, 4500000.0);
        RentalCar car2 = new RentalCar("Kia", "K5");
        check("Автоматический айди работает правильно", car2.getId() == car1.getId() + 1);
        check("Конструктор ставит цену 15000", car2.getPrice() == 15000.0);
        check("Первая аренда  успешно", car1.rent());
        check("Повторная аренда занятой машины запрещена", !car1.rent());
        car1.reterncar();
        check("После возврата машина снова свободна", !car1.isRented());
        car2.applydiscond(20);
        check("Скидка 20% снижает цену с 15000 до 12000", car2.getPrice() == 12000.0);
        RentalAgency agency = new RentalAgency(2);
        check("Средняя цена в пустом гараже равна 0", agency.avprice() == 0.0);
        check("Удаление из пустого гаража возвращает false", !agency.removeid(1));
        check("Добавление 1-й машины успешно", agency.add(car1));
        check("Добавление 2-й машины успешно", agency.add(car2));
        RentalCar car3 = new RentalCar("BMW", "M5", 2024, 5000000.0);
        check("Добавление 3-й машины в полный гараж возвращает false", !agency.add(car3));
        check("Поиск машины по айдй ", agency.findid(car1.getId()) == car1);
        check("Удаление машины по айди успешно ", agency.removeid(car1.getId()));
        check("После удаления машина больше нету ", agency.findid(car1.getId()) == null);
            boolean priceRejected = false;
            try {
                new RentalCar("BMW", "e39", 1999, -3500000.0);
            } catch (IllegalArgumentException e) {
                priceRejected = true;
            }
            check("Отрицательная цена вызывает ошибку IllegalArgumentException", priceRejected);
        boolean brandRejected = false;
        try {
            car2.setBrand("   ");
        } catch (IllegalArgumentException e) {
            brandRejected = true;
        }
        check("Пустая марка вызывает ошибку IllegalArgumentException", brandRejected);
        System.out.println("\nПройдено: " + passed + ", Провалено: " + failed);
    }
    private static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name);
            failed++;
        }
    }
}
