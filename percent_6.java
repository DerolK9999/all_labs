import java.util.Locale;
import java.util.Scanner;

public class percent_6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=== 1. Расчёт итоговой суммы (сложный процент) ===");
        System.out.print("Введите начальное число: ");
        double principal = scanner.nextDouble();
        System.out.print("Введите процент за период (%): ");
        double rate = scanner.nextDouble();
        System.out.print("Введите количество периодов: ");
        int periods = scanner.nextInt();

        double finalAmount = principal * Math.pow(1 + rate / 100.0, periods);
        System.out.printf("Итоговое значение через %d периодов: %.4f%n%n", periods, finalAmount);

        System.out.println("=== 2. Обратный расчёт (поиск необходимого процента) ===");
        System.out.print("Введите Число1 (начальное): ");
        double startValue = scanner.nextDouble();
        System.out.print("Введите Число2 (целевое): ");
        double targetValue = scanner.nextDouble();
        System.out.print("Введите количество периодов N: ");
        int n = scanner.nextInt();

        if (startValue <= 0 || targetValue <= 0 || n <= 0) {
            System.out.println("Ошибка: значения и количество периодов должны быть больше 0.");
            scanner.close();
            return;
            
        }

        double requiredRate = (Math.pow(targetValue / startValue, 1.0 / n) - 1.0) * 100.0;
        System.out.printf("Необходимый процент за период: %.4f%%%n", requiredRate);
    scanner.close();
    }
}