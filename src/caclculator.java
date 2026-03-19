import java.util.Locale;
import java.util.Scanner;

public class caclculator {
    public  static void main(String[] args) {
        while (true) {
            Scanner cal = new Scanner(System.in);
            cal.useLocale(Locale.US); // Імпортуванян стандарту . для не цілих чисел ( В українській локалізації це ,)
            System.out.print("Введіть значення 1:");
            float num1 = cal.nextFloat();
            System.out.print("Введіть значення 2:");
            float num2 = cal.nextFloat();
            System.out.print("Введіть операцію(+, -, /, *):");
            String operation = cal.next(); //  String для символів
            if (operation.equals("-")) {
                if (num1 < num2) {
                    float res = num1 - num2;
                    System.out.println("Твоє значення = " + res);
                } else {
                    float res = num1 - num2;
                    System.out.println("Твоє значення = " + res);
                }
            }
            if (operation.equals("+")) { // Operation.equals замінює == у перевірці умови
                float res = num1 + num2;
                System.out.println("Твоє значення = " + res);
            }
            if (operation.equals("/")) {
                if (num1 == 0 || num2 == 0) { // || означає або наприклад в пайтон ',' це або, а в джаві ||
                    System.out.println("Помилка!!! 0 не ділиться");
                } else {
                    float res = num1 / num2;
                    System.out.println("Твоє значення = " + res);
                }
            }
            if (operation.equals("*")) {
                float res = num1 * num2;
                System.out.println("Твоє значення = " + res);
            }
        }
    }


}
