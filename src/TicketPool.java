public class TicketPool {

    private int availableTickets;

    public TicketPool(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public synchronized boolean bookTicket(String userName){

        if (availableTickets <= 0){
            return false;
        } else {
            try {
                Thread.sleep(10);
            }  catch (InterruptedException e) {
                e.printStackTrace();
            }
            availableTickets--;
            System.out.println(userName + " bought a ticket! Remaining: " + availableTickets);
            return true;
        }
    }




}
