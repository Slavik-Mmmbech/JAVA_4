package java4;

import java.util.Objects;

class Building {
    protected String address;
    protected double area;
    protected int floors;

    public Building(String address, double area, int floors) {
        this.address = address;
        this.area = area;
        this.floors = floors;
    }

    // геттеры (для 4 задания)
    public double getArea() { return area; }
    public int getFloors() { return floors; }

    // Проявление полиморфизма
    public String getDescription() {
        return String.format("Здание по адресу: %s, площадь: %.1f кв.м, этажей: %d",
                address, area, floors);
    }

    // Формула годовой стоимости
    public double getAnnualCost() {
        return (area * 50) + (floors * 1500);
    }

    // Переопределение toString() в базовом классе
    @Override
    public String toString() {
        return String.format("Building{address='%s', area=%.1f, floors=%d}",
                address, area, floors);
    }

    // Переопределение equals() в базовом классе
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Building building = (Building) o;
        return Double.compare(building.area, area) == 0 &&
                floors == building.floors &&
                Objects.equals(address, building.address);
    }

    // Переопределение hashCode() в базовом классе
    @Override
    public int hashCode() {
        return Objects.hash(address, area, floors);
    }
}

// Наследник 1: Жилой дом
class House extends Building {
    private final int numberOfRooms; // Собственное поле

    public House(String address, double area, int floors, int numberOfRooms) {
        super(address, area, floors);
        this.numberOfRooms = numberOfRooms;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + String.format(" | Жилой дом, комнат: %d", numberOfRooms);
    }

    // Переопределение для учета нового поля numberOfRooms
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        House house = (House) o;
        return numberOfRooms == house.numberOfRooms;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numberOfRooms);
    }

    @Override
    public String toString() {
        return String.format("House{address='%s', area=%.1f, floors=%d, rooms=%d}",
                address, area, floors, numberOfRooms);
    }
}

// Наследник 2: Офисное здание
class OfficeBuilding extends Building {
    private int numberOfDesks; // Собственное поле

    public OfficeBuilding(String address, double area, int floors, int numberOfDesks) {
        super(address, area, floors);
        this.numberOfDesks = numberOfDesks;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + String.format(" | Офисный центр, рабочих мест: %d", numberOfDesks);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        OfficeBuilding that = (OfficeBuilding) o;
        return numberOfDesks == that.numberOfDesks;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numberOfDesks);
    }

    @Override
    public String toString() {
        return String.format("OfficeBuilding{address='%s', area=%.1f, floors=%d, desks=%d}",
                address, area, floors, numberOfDesks);
    }
}

// Наследник 3: Школа
class SchoolBuilding extends Building {
    private int numberOfClassrooms; // Собственное поле

    public SchoolBuilding(String address, double area, int floors, int numberOfClassrooms) {
        super(address, area, floors);
        this.numberOfClassrooms = numberOfClassrooms;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + String.format(" | Школа, классов: %d", numberOfClassrooms);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        SchoolBuilding that = (SchoolBuilding) o;
        return numberOfClassrooms == that.numberOfClassrooms;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numberOfClassrooms);
    }

    @Override
    public String toString() {
        return String.format("SchoolBuilding{address='%s', area=%.1f, floors=%d, classrooms=%d}",
                address, area, floors, numberOfClassrooms);
    }
}

