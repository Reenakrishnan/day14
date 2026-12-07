
import java.util.*;

public class Task3_PriorityQueue {

    public static void main(String[] args) {

        Comparator<Ticket> comparator =
            Comparator.comparingInt(
                (Ticket t) -> t.priority
            ).reversed()
            .thenComparing(t -> t.creationTime)
            .thenComparingInt(t -> t.ticketNumber);

        PriorityQueue<Ticket> queue =
                new PriorityQueue<>(comparator);

        queue.addAll(TicketData.getTickets());

        System.out.println("Serving Support Tickets:");

        while (!queue.isEmpty()) {

            Ticket t = queue.poll();

            System.out.println(
                "Serving Ticket: " + t.ticketNumber +
                " | User: " + t.user +
                " | Priority: " + t.priority
            );
        }
    }
}
