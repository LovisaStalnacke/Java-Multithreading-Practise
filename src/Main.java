import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        int initialTickets = 100;
        TicketPool ticketPool = new TicketPool(initialTickets);
        AtomicInteger successfulBookings = new AtomicInteger(0);

        ExecutorService executor = Executors.newFixedThreadPool(20);

        System.out.println("Ticket sales begin! Number of tickets: " + ticketPool.getAvailableTickets());
        long startTime = System.currentTimeMillis();

        for (int i = 1; i <= 500; i++) {
            User user = new User("User-" + i, ticketPool, successfulBookings);
            executor.submit(user);
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        long endTime = System.currentTimeMillis();

        System.out.println("--------------------------------------------------");
        System.out.println("The ticket release is over!");
        System.out.println("Initial tickets: " + initialTickets);
        System.out.println("Total tickets sold: " + successfulBookings.get());
        System.out.println("Remaining tickets: " + ticketPool.getAvailableTickets());
        System.out.println("Total time taken: " + (endTime - startTime) + "ms");
    }
}
