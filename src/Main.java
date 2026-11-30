import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        int initialTickets = 100;
        TicketPool ticketPool = new TicketPool(initialTickets);
        AtomicInteger successfulBookings = new AtomicInteger(0);

        List<Thread> threads = new ArrayList<>();

        System.out.println("Ticket sales begin! Number of tickets: " + ticketPool.getAvailableTickets());

        for (int i = 1; i <= 500; i++) {
            User user = new User("User-" + i, ticketPool, successfulBookings);
            Thread thread = new Thread(user);
            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("--------------------------------------------------");
        System.out.println("The ticket release is over!");
        System.out.println("Initial tickets: " + initialTickets);
        System.out.println("Total tickets sold: " + successfulBookings.get());
        System.out.println("Remaining tickets: " + ticketPool.getAvailableTickets());


    }




}
