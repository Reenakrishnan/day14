
import java.util.*;

public class Task1_RemoveDuplicates {

    public static void main(String[] args) {

        List<Ticket> tickets = TicketData.getTickets();

        // Sort by creation time
        tickets.sort(
            Comparator.comparing(t -> t.creationTime)
        );

        LinkedHashSet<Ticket> uniqueTickets =
                new LinkedHashSet<>(tickets);

        System.out.println("Original Tickets: " + tickets.size());
        System.out.println("After Removing Duplicates: "
                + uniqueTickets.size());

        System.out.println("\nUnique Tickets:");

        for (Ticket t : uniqueTickets) {
            System.out.println(t);
        }
    }
}