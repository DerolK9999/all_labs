import java.util.Scanner;

class InvalidYearInputException extends Exception {
    public InvalidYearInputException(String message) {
        super(message);
    }
}

public class LeapYear_8 {
    public static boolean isLeapYear(String rawInput) throws InvalidYearInputException {
        int year;
        try {
            year = Integer.parseInt(rawInput.trim());
        } catch (NumberFormatException e) {
            throw new InvalidYearInputException("Введено не целое число: \"" + rawInput + "\"");
        }

        if (year <= 0) {
            throw new InvalidYearInputException("Год должен быть положительным числом, получено: " + year);
        }

        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите год: ");
        String input = scanner.nextLine();

        try {
            boolean leap = isLeapYear(input);
            System.out.println(input.trim() + " год " + (leap ? "високосный." : "не високосный."));
        } catch (InvalidYearInputException e) {
            System.err.println("Обработано исключение: " + e.getMessage());
        }
        scanner.close();
    }
}