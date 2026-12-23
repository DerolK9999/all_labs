import java.util.ArrayList;
import java.util.List;

// Класс для агрегации: существует независимо от университета
class Professor {
    private final String name;

    public Professor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

// Класс для композиции: создаётся и живёт только внутри университета
class Department {
    private final String title;

    public Department(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

class University {
    private final String name;
    private final List<Department> departments = new ArrayList<>(); // Композиция
    private final List<Professor> professors;                       // Агрегация

    public University(String name, List<Professor> externalProfessors) {
        this.name = name;
        // Композиция: объекты создаются непосредственно внутри владельца
        this.departments.add(new Department("Кафедра программной инженерии"));
        this.departments.add(new Department("Кафедра высшей математики"));
        // Агрегация: принимаем ссылки на уже существующие внешние объекты
        this.professors = new ArrayList<>(externalProfessors);
    }

    public void printInfo() {
        System.out.println("Университет: " + name);
        System.out.print("Кафедры: ");
        departments.forEach(d -> System.out.print(d.getTitle() + "; "));
        System.out.print("\nПреподаватели: ");
        professors.forEach(p -> System.out.print(p.getName() + "; "));
        System.out.println("\n");
    }
}

public class compositing_3 {
    public static void main(String[] args) {
        // Преподаватели создаются независимо от университета
        Professor prof1 = new Professor("Иванов И.И.");
        Professor prof2 = new Professor("Петрова А.С.");
        List<Professor> staff = List.of(prof1, prof2);

        University university = new University("Политехнический университет", staff);
        university.printInfo();

        // Уничтожаем объект университета
        university = null;
        System.out.println("Университет закрыт (объект удалён). Кафедры больше недоступны.");

        // Преподаватели продолжают существовать (агрегация)
        System.out.println("Преподаватели продолжают работать: " + prof1.getName() + ", " + prof2.getName());
    }
}