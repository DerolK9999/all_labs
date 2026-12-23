// Программа иллюстрирует пользу и возможный вред полиморфизма.

public class polymofph_3 {

    // Базовый тип определяет единый интерфейс для объектов разных видов.
    static abstract class Payment {
        protected double amount;

        public Payment(double amount) {
            this.amount = amount;
        }

        public abstract void pay();

        public void showAmount() {
            System.out.println("Сумма: " + amount);
        }
    }

    static class CardPayment extends Payment {
        public CardPayment(double amount) {
            super(amount);
        }

        @Override
        public void pay() {
            System.out.println("Оплата " + amount + " руб. банковской картой");
        }
    }

    static class CashPayment extends Payment {
        public CashPayment(double amount) {
            super(amount);
        }

        @Override
        public void pay() {
            System.out.println("Оплата " + amount + " руб. наличными");
        }
    }

    static class CryptoPayment extends Payment {
        public CryptoPayment(double amount) {
            super(amount);
        }

        @Override
        public void pay() {
            System.out.println("Оплата " + amount + " руб. криптовалютой");
        }
    }

    public static void main(String[] args) {
        // Польза полиморфизма:
        // переменная и массив имеют базовый тип Payment,
        // но вызывается реализация конкретного объекта.
        Payment[] payments = {
            new CardPayment(1500),
            new CashPayment(700),
            new CryptoPayment(2200)
        };

        System.out.println("ПОЛЬЗА ПОЛИМОРФИЗМА:");
        for (Payment payment : payments) {
            payment.showAmount();
            payment.pay();
        }

        // Вред неправильно организованного полиморфизма:
        // проверка конкретного класса через instanceof делает код хрупким.
        System.out.println("\nВРЕД ПРИ НЕПРАВИЛЬНОМ ИСПОЛЬЗОВАНИИ:");
        Payment payment = new CardPayment(500);

        if (payment instanceof CardPayment) {
            CardPayment card = (CardPayment) payment;
            card.pay();
            System.out.println("Код привязан к конкретному типу CardPayment");
        }

        // Если появится новый способ оплаты, данная ветка может не сработать.
        // Кроме того, при добавлении новых классов придётся менять все проверки.
        // Поэтому полиморфный вызов pay() в цикле выше является более гибким решением.

        // Полиморфизм не избавляет от ошибок проектирования:
        // новый класс обязательно должен правильно реализовать общий контракт pay().
        System.out.println("\nПРЕДУПРЕЖДЕНИЕ:");
        System.out.println("Полиморфизм полезен при общей роли и семантике объектов.");
        System.out.println("Он вреден, когда используется ради наследования или заменяется проверками типов.");
    }
}
