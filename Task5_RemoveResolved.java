
import java.util.*;

public class Task5_RemoveResolved {

    public static void main(String[] args) {

        List<Ticket> tickets = TicketData.getTickets();

        System.out.println("Original Ticket Count: "
                + tickets.size());

        Iterator<Ticket> iterator = tickets.iterator();

        while (iterator.hasNext()) {

            Ticket t = iterator.next();

            if (t.resolved) {
                iterator.remove();
            }
        }

        System.out.println("After Removing Resolved Tickets: "
                + tickets.size());

        System.out.println("\nPending Tickets:");

        for (Ticket t : tickets) {
            System.out.println(t);
        }
    }
}