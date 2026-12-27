public class main {
    public static void main(String[] args) {
        RentalAgency agency = new RentalAgency(3);
        RentalCar car1 = new RentalCar("Lexus", "Rx350", 2007, 4500000.0);
        RentalCar car2 = new RentalCar("Mitsubishi", "Outlander", 2012, 3500000.0);
        RentalCar car3 = new RentalCar("Kia", "K5");
        RentalCar car4 = new RentalCar("lexus","Lx 600", 2026, 6500000.0);
        System.out.println("Добавление машины");
        System.out.println("Добавленные авто 1: " + agency.add(car1));
        System.out.println("Добавленные авто 2: " + agency.add(car2));
        System.out.println("Добавленные авто 3: " + agency.add(car3));
        System.out.println("Добавленные авто 4(Переполнено!): " + agency.add(car4));
        System.out.println("\n Все машины:");
        agency.printall();
        System.out.println("\n Методы взаимодействия (аренда, скидка, возврат)");
        System.out.println("Арендовать 1: " + car1.rent());
        System.out.println("Арендовать 1 еще раз : " + car1.rent());
        car2.applydiscond(20);
        System.out.println("Машина после скидки: " + car2);
        System.out.println("\n Свободные машины");
        agency.printavai();
        car1.reterncar();
        System.out.println("1 машину вернули \n Свободные машины остались");
        agency.printavai();
        System.out.println("Статистика поиск удаление");
        System.out.println("Cред цена: " + agency.avprice());
        System.out.println("Поиск 2 авто: " + agency.findid(2));
        System.out.println("Удалить авто 2: " + agency.removeid(2));
        agency.printall();
        System.out.println("Проверка валидаций: ");
        try {
            new RentalCar("BWM", "e39", 1999, -3500000.0);
        }catch (IllegalArgumentException e){
            System.out.println("Ошибка найдена: " + e.getMessage());
        }
    }
}
