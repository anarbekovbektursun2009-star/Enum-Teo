package HomeTask;

import Task1.Regions;

import java.util.Scanner;

import static HomeTask.Week.*;

public class Main {

    public static void main(String[] args) {
    Scanner scanner=new Scanner(System.in);

        System.out.print("Бугунку кунду ангисче жазыңыз: ");
        String wday = scanner.nextLine().toUpperCase();

        Week day = Week.valueOf(wday);

        switch (day) {
            case MONDAY:
                System.out.println("Бугун Джава курстан жаны тема отобуз");
                break;
            case TUESDAY:
                System.out.println("Бугун жаны откон темадан практика отот");
                break;
            case WEDNESDAY:
                System.out.println("Бугун Джава курстан жаны тема отобуз");
                break;
            case THURSDAY:
                System.out.println("Бугун жаны откон темадан практика отот");
                break;
            case FRIDAY:
                System.out.println("Бугун Джава курстан жаны тема отобуз");
                break;
            case SATURDAY:
                System.out.println("Выходной");
                break;
            case SUNDAY:
                System.out.println("Выходной");
                break;
        }


    }
}
