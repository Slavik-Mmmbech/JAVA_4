/package java4;

public class Task2 {
    public static void main(String[] args) {
        // Создание экземпляров
        Building myHouse = new House("ул. Ленина, 10", 150.5, 2, 5);
        Building myOffice = new OfficeBuilding("пр. Мира, 45", 1200.0, 9, 150);
        Building mySchool = new SchoolBuilding("ул. Школьная, 1", 2500.0, 3, 40);

        Building[] buildings = {myHouse, myOffice, mySchool};

        System.out.println("Демонстрация полиморфизма getDescription");
        for (Building b : buildings) {
            System.out.println(b.getDescription());
            System.out.printf("Годовая стоимость обслуживания: %.2f руб.\n\n", b.getAnnualCost());
        }

        System.out.println("toString()");
        for (Building b : buildings) {
            System.out.println(b.toString());
        }

        System.out.println("\nequals() и hashCode()");
        Building sameHouse = new House("ул. Ленина, 10", 150.5, 2, 5);
        Building differentHouse = new House("ул. Ленина, 10", 150.5, 2, 6); // Другое кол-во комнат

        System.out.println("myHouse.equals(sameHouse): " + myHouse.equals(sameHouse)); // true
        System.out.println("myHouse.equals(differentHouse): " + myHouse.equals(differentHouse)); // false
        System.out.println("myHouse.hashCode() == sameHouse.hashCode(): " + (myHouse.hashCode() == sameHouse.hashCode())); // true
    }
}
