
import java.util.*;

public class Task2_SortTickets {

    public static void main(String[] args) {

        List<Ticket> tickets = TicketData.getTickets();

        Comparator<Ticket> comparator =
            Comparator.comparingInt(
                (Ticket t) -> t.priority
            ).reversed()
            .thenComparing(t -> t.creationTime)
            .thenComparingInt(t -> t.ticketNumber);

        tickets.sort(comparator);

        System.out.println("Tickets Sorted by Priority:");

        for (Ticket t : tickets) {
            System.out.println(t);
        }
    }
}