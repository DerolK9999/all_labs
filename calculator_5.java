import java.util.Scanner;
 
public class calculator_5 {
    static Scanner scanner = new Scanner(System.in);
 
    public static void main(String[] args) {
        int a = getInt();
        int b = getInt();
        char operation = getOperation();
        double result = calc(a,b,operation);
        System.out.println("Результат операции: "+result);
    }
 
    public static int getInt(){
        System.out.println("Введите число:");
        int num;
        if(scanner.hasNextInt()){
            num = scanner.nextInt();
        } else {
            System.out.println("Вы допустили ошибку при вводе числа. Попробуйте еще раз.");
            scanner.next();//рекурсия
            num = getInt();
        }
        return num;
    }
 
    public static char getOperation(){
        System.out.println("Введите операцию:");
        char operation;
        if(scanner.hasNext()){
            operation = scanner.next().charAt(0);
        } else {
            System.out.println("Вы допустили ошибку при вводе операции. Попробуйте еще раз.");
            scanner.next();//рекурсия
            operation = getOperation();
        }
        return operation;
    }
 
    public static double calc(int a, int b, char operation){
        double result;
        switch (operation){
            case '+':
                result = a+b;
                break;
            case '-':
                result = a-b;
                break;
            case '*':
                result = a*b;
                break;
            case '/':
                result = a/b;
                break;
            case '^':
                result = Math.pow(a, b);
                break;
            default:
                System.out.println("Операция не распознана. Повторите ввод.");
                result = calc(a, b, getOperation());//рекурсия
        }
        return result;
    }
}