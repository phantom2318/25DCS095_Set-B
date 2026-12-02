package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        DaySales sales = new DaySales();
        Counter[] counters = new Counter[2];
        counters[0] = new DineInCounter(new String[] {"Pizza", "Soup", "Sushi", "Pasta"}, sales);
        counters[1] = new OnlineCounter(new String[] {"Soup", "Pasta", "Burger", "Pizza"}, sales);

        Thread[] threads = new Thread[counters.length];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (int i = 0; i < threads.length; i++) {
            threads[i].join();
        }

        System.out.println("\n\n---- Day summary ----\n\n");
        for (int i = 0; i < counters.length; i++) {
            System.out.println(counters[i].getName() + ": " + counters[i].getBills()
                    + " bill(s), " + counters[i].getRejected() + " rejected, Rs. "
                    + counters[i].getAmount());
        }
        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + (counters[0].getRejected() + counters[1].getRejected()));
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
