
import java.util.*;

public class Task4_TicketReports {

    public static void main(String[] args) {

        List<Ticket> tickets = TicketData.getTickets();

        HashMap<String, Integer> categoryReport =
                new HashMap<>();

        TreeMap<String, Integer> userReport =
                new TreeMap<>();

        for (Ticket t : tickets) {

            // Category-wise count
            categoryReport.put(
                t.category,
                categoryReport.getOrDefault(t.category, 0) + 1
            );

            // User-wise count
            userReport.put(
                t.user,
                userReport.getOrDefault(t.user, 0) + 1
            );
        }

        System.out.println("Category-wise Ticket Report:");

        for (Map.Entry<String, Integer> entry :
                categoryReport.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

        System.out.println("\nUser-wise Ticket Report:");

        for (Map.Entry<String, Integer> entry :
                userReport.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }
    }
}
