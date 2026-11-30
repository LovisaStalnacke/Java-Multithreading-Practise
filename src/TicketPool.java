import java.util.concurrent.atomic.AtomicInteger;

public class TicketPool {

    private AtomicInteger availableTickets;

    public TicketPool(int initialTickets) {
        this.availableTickets = new AtomicInteger(initialTickets);
    }

    public int getAvailableTickets() {
        return availableTickets.get();
    }

    public boolean bookTicket(String userName){

        while(true){
            int current = availableTickets.get();

            if(current <= 0){
                return false;
            }

            int next = current - 1;

            if (availableTickets.compareAndSet(current, next)) {

                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println(userName + " bought a ticket! Remaining: " + next);
                return true;
            }
        }
    }
}
