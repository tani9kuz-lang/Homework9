import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //Task 1 - method
    public static void counterYears(int year) {
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println(year + " год - високосный год");
        } else {
            System.out.println(year + " год - невисокосный год");
        }
    }

    //Task 2 - method
    public static void definitionSystem(int deviceYear, int osType) {
        if (deviceYear < 2015 && osType == 1) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (deviceYear < 2015 && osType == 0) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (deviceYear >= 2015 && osType == 1) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (deviceYear >= 2015 && osType == 0) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
    }

    //Task 3 - method
    public static void determiningDeliveryTime(int deliveryDistance){
        if (deliveryDistance <=  && deliveryDistance > 0) {
            System.out.println("Потребуется один день");
        } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
            System.out.println("Потребуется 2 дня на доставку");
        } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
            System.out.println("Потребуется 3 дня на доставку");
        } else {
            System.out.println("Свыше 100 км доставки нет");
        }
    }



    public static void main(String[] args) {

        //Task 1 - console output
        int year = 2021;
        counterYears(year);

        //Task 2 - console output
        int deviceYear = 2020;
        int osType = 1;
        definitionSystem(deviceYear, osType);

        //Task 3 - console output
        int deliveryDistance = 15;
        determiningDeliveryTime(deliveryDistance);
    }
}