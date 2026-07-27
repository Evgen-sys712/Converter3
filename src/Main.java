import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("App for measures converting.");
        System.out.println("Version 1.0.");
        System.out.println("Fahrenheits <-> Celsius\n");

        double fahrenheits;
        while (true){
            System.out.print("Введіть температуру в фаренгейтах: ");

            if(sc.hasNextDouble()){
                fahrenheits = sc.nextDouble();
                break;
            }else {
                System.out.println("Помилка!Введіть число!");
                sc.next();
            }
        }
        double celsiusResult = convFahrenheitsToCelsius(fahrenheits);
        System.out.printf("Результат: %.4f C%n\n", celsiusResult);

        double celsius;
        while (true){
            System.out.print("Введіть температуру в цельсіях: ");

            if (sc.hasNextDouble()){
                celsius = sc.nextDouble();
                break;
            }else {
                System.out.println("Помилка!Введіть число!");
                sc.next();
            }
        }

        double fahrenheitsResult = convCelsiusToFahrenheits(celsius);
        System.out.printf("Результат: %.4f F%n\n", fahrenheitsResult);

    }
    private static double convFahrenheitsToCelsius(double fahrenheits){
        double celsius = (fahrenheits - 32) * 5 / 9;
        return celsius;
    }
    private static double convCelsiusToFahrenheits(double celsius){
        double fahrenheits = celsius * 9 / 5 + 32;
        return fahrenheits;
    }
}