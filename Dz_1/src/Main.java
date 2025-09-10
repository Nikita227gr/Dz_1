import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        double rubles = 30002.7;
        double rateUSD = 78.5;
        double dollars = rubles / rateUSD;
        System.out.printf("У вас на счету %s рублей. В долларах это %s долларов. Так держать!\n", rubles, dollars);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите погоду: ");
        String weather = scanner.next();
        if (weather.equals("Дождь")){
            System.out.println("Беру с собой зонт");
        }
        else {
            System.out.println("Иду налегке");
        }
        System.out.println("Люблю гулять!");

        System.out.println("Введите кол-во яйц: ");
        int eggs = scanner.nextInt();
        if (eggs >= 3){
            System.out.println("Рекомендую приготовить омлет.");
        }
        else {
            System.out.println("Рекомендую позавтракать бутербродами.");
        }
        System.out.println("Приятного аппетита!");
    }
}