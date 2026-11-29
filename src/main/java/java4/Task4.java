package java4;

public class Task4 {
    public static void main(String[] args) {
        Building[] buildings = {
                new House("ул. Ленина, 10",        150.5, 2, 5),
                new House("ул. Садовая, 7",        220.0, 3, 8),
                new OfficeBuilding("пр. Мира, 45", 1200.0, 9, 150),
                new OfficeBuilding("ул. Тверская, 12", 800.0, 5, 90),
                new SchoolBuilding("ул. Школьная, 1", 2500.0, 3, 40),
                new SchoolBuilding("пр. Победы, 30",  1800.0, 4, 30)
        };

        // 2. Аккумуляторы общего результата
        double totalCost = 0;
        double totalArea = 0;
        int totalFloors = 0;
        Building mostExpensive = buildings[0];

        System.out.println("=== ОБСЛУЖИВАНИЕ ФОНДА ЗДАНИЙ РАЙОНА ===\n");

        // 3. Один цикл на весь массив
        int number = 1;
        for (Building b : buildings) {
            System.out.println("--- Здание №" + number++ + " ---");

            // Общий переопределённый метод: результат зависит от фактического типа
            System.out.println("getDescription(): " + b.getDescription());

            // Вывод через toString() (неявный вызов при конкатенации строк)
            System.out.println("toString():       " + b);

            double cost = b.getAnnualCost();
            System.out.printf("Годовая стоимость: %.2f руб.%n%n", cost);

            // Накопление общего результата
            totalCost += cost;
            totalArea += b.getArea();
            totalFloors += b.getFloors();
            if (cost > mostExpensive.getAnnualCost()) {
                mostExpensive = b;
            }
        }

        // 4. Итоги по предметной области
        System.out.println("=============== ИТОГО ===============");
        System.out.println("Всего зданий в фонде:        " + buildings.length);
        System.out.printf("Суммарная площадь:           %.1f кв.м%n", totalArea);
        System.out.println("Суммарное число этажей:      " + totalFloors);
        System.out.printf("ОБЩИЙ ГОДОВОЙ БЮДЖЕТ:        %.2f руб.%n", totalCost);
        System.out.printf("Средняя стоимость на здание: %.2f руб.%n", totalCost / buildings.length);
        System.out.println("Самое дорогое здание:        " + mostExpensive);
    }
}

