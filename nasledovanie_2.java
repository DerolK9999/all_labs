// Программа иллюстрирует пользу и вред наследования в ООП.

public class nasledovanie_2 {

    // Базовый класс содержит общие данные и поведение сотрудников.
    static class Employee {
        protected String name;
        protected double salary;

        public Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        public double calculateBonus() {
            return salary * 0.10;
        }

        public void showInfo() {
            System.out.println(name + " - премия: " + calculateBonus());
        }
    }

    // Польза наследования: повторное использование кода базового класса.
    // Польза полиморфизма: разные классы используют общий метод по-своему.
    static class Manager extends Employee {
        public Manager(String name, double salary) {
            super(name, salary);
        }

        @Override
        public double calculateBonus() {
            return salary * 0.20;
        }
    }

    static class Developer extends Employee {
        public Developer(String name, double salary) {
            super(name, salary);
        }

        @Override
        public double calculateBonus() {
            return salary * 0.15;
        }
    }

    // Неправильный пример наследования.
    // CreditAccount НЕ является Employee, поэтому наследование здесь ошибочно.
    // Такая связь создаёт лишние поля и неправдоподобные методы и усложняет программу.
    static class WrongCreditAccount extends Employee {
        public WrongCreditAccount(String name, double salary) {
            super(name, salary);
        }

        @Override
        public void showInfo() {
            System.out.println("Ошибка: клиент показан как сотрудник");
        }
    }

    // Правильная модель для кредитного счёта.
    static class CreditAccount {
        private double limit;

        public CreditAccount(double limit) {
            this.limit = limit;
        }

        public void showInfo() {
            System.out.println("Кредитный счёт: лимит " + limit);
        }
    }

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Александр", 50000),
            new Manager("Марина", 70000),
            new Developer("Иван", 60000)
        };

        System.out.println("ПОЛЬЗА НАСЛЕДОВАНИЯ И ПОЛИМОРФИЗМА:");
        for (Employee employee : staff) {
            employee.showInfo();
        }

        System.out.println("\nПРИМЕР НЕПРАВИЛЬНОГО НАСЛЕДОВАНИЯ:");
        WrongCreditAccount wrong = new WrongCreditAccount("Клиент", 10000);
        wrong.showInfo();

        System.out.println("При таком наследовании клиент получает поле salary");
        System.out.println("и методы Employee, которые ему не принадлежат.");

        System.out.println("\nИСПРАВЛЕННЫЙ ПРИМЕР:");
        CreditAccount account = new CreditAccount(100000);
        account.showInfo();
        System.out.println("Классы CreditAccount и Employee связаны не наследованием,");
        System.out.println("а представляют собой отдельные понятия.");
    }
}
