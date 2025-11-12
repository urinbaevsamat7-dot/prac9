import java.util.ArrayList;
import java.util.List;

// Подсистема бронирования номеров
class RoomBookingSystem {
    public void bookRoom(String guestName) {
        System.out.println("Номер успешно забронирован для: " + guestName);
    }
    public void cancelBooking(String guestName) {
        System.out.println("Бронирование номера отменено для: " + guestName);
    }
}

// Подсистема ресторана
class RestaurantSystem {
    public void bookTable(String guestName) {
        System.out.println("Стол забронирован для: " + guestName);
    }
    public void orderFood(String guestName) {
        System.out.println("Еда заказана для гостя: " + guestName);
    }
}

// Подсистема мероприятий
class EventManagementSystem {
    public void organizeEvent(String eventName) {
        System.out.println("Мероприятие организовано: " + eventName);
    }
    public void bookEquipment(String eventName) {
        System.out.println("Оборудование заказано для мероприятия: " + eventName);
    }
}

// Подсистема уборки
class CleaningService {
    public void scheduleCleaning(String roomName) {
        System.out.println("Уборка запланирована для комнаты: " + roomName);
    }
    public void cleanNow(String roomName) {
        System.out.println("Уборка выполняется в комнате: " + roomName);
    }
}

// Дополнительная подсистема — такси
class TaxiService {
    public void orderTaxi(String guestName) {
        System.out.println("Такси заказано для: " + guestName);
    }
}

// Фасад
class HotelFacade {
    private RoomBookingSystem roomSystem;
    private RestaurantSystem restaurantSystem;
    private EventManagementSystem eventSystem;
    private CleaningService cleaningService;
    private TaxiService taxiService;

    public HotelFacade() {
        roomSystem = new RoomBookingSystem();
        restaurantSystem = new RestaurantSystem();
        eventSystem = new EventManagementSystem();
        cleaningService = new CleaningService();
        taxiService = new TaxiService();
    }

    public void bookRoomWithServices(String guestName) {
        System.out.println("=== Сценарий: бронирование номера с услугами ===");
        roomSystem.bookRoom(guestName);
        restaurantSystem.orderFood(guestName);
        cleaningService.scheduleCleaning(guestName);
        System.out.println("=== Готово ===\n");
    }

    public void organizeEvent(String eventName, String[] guests) {
        System.out.println("=== Сценарий: организация мероприятия ===");
        eventSystem.organizeEvent(eventName);
        eventSystem.bookEquipment(eventName);
        for (String guest : guests) {
            roomSystem.bookRoom(guest);
        }
        System.out.println("=== Готово ===\n");
    }

    public void bookRestaurantTableWithTaxi(String guestName) {
        System.out.println("=== Сценарий: бронирование стола с такси ===");
        restaurantSystem.bookTable(guestName);
        taxiService.orderTaxi(guestName);
        System.out.println("=== Готово ===\n");
    }

    public void cancelRoom(String guestName) {
        roomSystem.cancelBooking(guestName);
    }

    public void requestImmediateCleaning(String roomName) {
        cleaningService.cleanNow(roomName);
    }
}

// Клиент
public class Main {
    public static void main(String[] args) {
        HotelFacade hotel = new HotelFacade();

        hotel.bookRoomWithServices("Самат");
        hotel.organizeEvent("Tech Conference", new String[]{"Алия", "Дейв", "Марат"});
        hotel.bookRestaurantTableWithTaxi("Сергей");

        hotel.requestImmediateCleaning("Номер 305");
        hotel.cancelRoom("Самат");
    }
}



// Абстрактный компонент
abstract class OrganizationComponent {
    protected String name;

    public OrganizationComponent(String name) {
        this.name = name;
    }

    public abstract void showStructure(String indent);
    public abstract double getBudget();
    public abstract int getEmployeeCount();
}

// Класс "Сотрудник" (лист)
class Employee extends OrganizationComponent {
    private String position;
    private double salary;

    public Employee(String name, String position, double salary) {
        super(name);
        this.position = position;
        this.salary = salary;
    }

    public void setSalary(double newSalary) {
        this.salary = newSalary;
    }

    @Override
    public void showStructure(String indent) {
        System.out.println(indent + "- " + name + " (" + position + "), $" + salary);
    }

    @Override
    public double getBudget() {
        return salary;
    }

    @Override
    public int getEmployeeCount() {
        return 1;
    }
}

// Класс "Отдел" (компоновщик)
class Department extends OrganizationComponent {
    private List<OrganizationComponent> components = new ArrayList<>();

    public Department(String name) {
        super(name);
    }

    public void add(OrganizationComponent component) {
        components.add(component);
    }

    public void remove(OrganizationComponent component) {
        components.remove(component);
    }

    @Override
    public void showStructure(String indent) {
        System.out.println(indent + "[Отдел: " + name + "]");
        for (OrganizationComponent c : components) {
            c.showStructure(indent + "   ");
        }
    }

    @Override
    public double getBudget() {
        double total = 0;
        for (OrganizationComponent c : components) {
            total += c.getBudget();
        }
        return total;
    }

    @Override
    public int getEmployeeCount() {
        int count = 0;
        for (OrganizationComponent c : components) {
            count += c.getEmployeeCount();
        }
        return count;
    }
}

// Клиент
class CompositeDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee("Алия", "Инженер", 300000);
        Employee e2 = new Employee("Марат", "Аналитик", 280000);
        Employee e3 = new Employee("Самат", "Разработчик", 350000);
        Employee e4 = new Employee("Жанна", "HR", 250000);

        Department devDept = new Department("Отдел разработки");
        devDept.add(e1);
        devDept.add(e3);

        Department hrDept = new Department("Отдел кадров");
        hrDept.add(e4);

        Department mainDept = new Department("Главный департамент");
        mainDept.add(devDept);
        mainDept.add(hrDept);
        mainDept.add(e2);

        mainDept.showStructure("");
        System.out.println("\nОбщий бюджет: " + mainDept.getBudget() + " ₸");
        System.out.println("Общее количество сотрудников: " + mainDept.getEmployeeCount());
    }
}
