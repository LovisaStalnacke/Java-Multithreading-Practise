import java.util.concurrent.atomic.AtomicInteger;

public class User implements Runnable {

    private String userName;
    private TicketPool ticketPool;
    private AtomicInteger successfulBookings;

    public User(String userName, TicketPool ticketPool, AtomicInteger successfulBookings) {
        this.userName = userName;
        this.ticketPool = ticketPool;
        this.successfulBookings = successfulBookings;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {}

    @Override
    public void run() {
        boolean success = ticketPool.bookTicket(userName);
        if (success) {
            successfulBookings.incrementAndGet();
        }
    }

}
