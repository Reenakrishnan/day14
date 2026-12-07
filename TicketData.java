
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TicketData {

    public static List<Ticket> getTickets() {

        List<Ticket> tickets = new ArrayList<>();

        tickets.add(new Ticket(101, "Asha", "Login issue", "Technical", 5, LocalDateTime.of(2026, 12, 1, 9, 0), false));
        tickets.add(new Ticket(102, "Rahul", "Payment failed", "Billing", 4, LocalDateTime.of(2026, 12, 1, 9, 15), false));
        tickets.add(new Ticket(103, "Priya", "Password reset", "Account", 3, LocalDateTime.of(2026, 12, 1, 9, 30), true));
        tickets.add(new Ticket(104, "Asha", "Login issue", "Technical", 5, LocalDateTime.of(2026, 12, 1, 10, 0), false));
        tickets.add(new Ticket(105, "Kiran", "Internet slow", "Network", 4, LocalDateTime.of(2026, 12, 1, 10, 15), false));

        tickets.add(new Ticket(106, "Meena", "App crash", "Technical", 5, LocalDateTime.of(2026, 12, 1, 10, 30), false));
        tickets.add(new Ticket(107, "Arun", "Refund request", "Billing", 2, LocalDateTime.of(2026, 12, 1, 10, 45), true));
        tickets.add(new Ticket(108, "Rahul", "Payment failed", "Billing", 4, LocalDateTime.of(2026, 12, 1, 11, 0), false));
        tickets.add(new Ticket(109, "Divya", "Email not working", "Technical", 3, LocalDateTime.of(2026, 12, 1, 11, 15), false));
        tickets.add(new Ticket(110, "Vijay", "Slow network", "Network", 5, LocalDateTime.of(2026, 12, 1, 11, 30), false));

        tickets.add(new Ticket(111, "Sana", "Account locked", "Account", 4, LocalDateTime.of(2026, 12, 1, 11, 45), true));
        tickets.add(new Ticket(112, "John", "Printer issue", "Hardware", 2, LocalDateTime.of(2026, 12, 1, 12, 0), false));
        tickets.add(new Ticket(113, "Priya", "Software error", "Technical", 5, LocalDateTime.of(2026, 12, 1, 12, 15), false));
        tickets.add(new Ticket(114, "Asha", "WiFi issue", "Network", 3, LocalDateTime.of(2026, 12, 1, 12, 30), true));
        tickets.add(new Ticket(115, "Kiran", "System hang", "Technical", 4, LocalDateTime.of(2026, 12, 1, 12, 45), false));

        tickets.add(new Ticket(116, "Meena", "Keyboard issue", "Hardware", 2, LocalDateTime.of(2026, 12, 1, 13, 0), true));
        tickets.add(new Ticket(117, "Arun", "Payment issue", "Billing", 5, LocalDateTime.of(2026, 12, 1, 13, 15), false));
        tickets.add(new Ticket(118, "Divya", "Password reset", "Account", 3, LocalDateTime.of(2026, 12, 1, 13, 30), false));
        tickets.add(new Ticket(119, "Vijay", "Server down", "Network", 5, LocalDateTime.of(2026, 12, 1, 13, 45), false));
        tickets.add(new Ticket(120, "Sana", "Mouse issue", "Hardware", 1, LocalDateTime.of(2026, 12, 1, 14, 0), true));

        tickets.add(new Ticket(121, "John", "Software update", "Technical", 3, LocalDateTime.of(2026, 12, 1, 14, 15), false));
        tickets.add(new Ticket(122, "Rahul", "Refund request", "Billing", 2, LocalDateTime.of(2026, 12, 1, 14, 30), true));
        tickets.add(new Ticket(123, "Priya", "Network issue", "Network", 4, LocalDateTime.of(2026, 12, 1, 14, 45), false));
        tickets.add(new Ticket(124, "Asha", "App crash", "Technical", 5, LocalDateTime.of(2026, 12, 1, 15, 0), false));
        tickets.add(new Ticket(125, "Kiran", "Monitor issue", "Hardware", 1, LocalDateTime.of(2026, 12, 1, 15, 15), true));

        tickets.add(new Ticket(126, "Meena", "Login problem", "Account", 4, LocalDateTime.of(2026, 12, 1, 15, 30), false));
        tickets.add(new Ticket(127, "Arun", "Internet slow", "Network", 3, LocalDateTime.of(2026, 12, 1, 15, 45), false));
        tickets.add(new Ticket(128, "Divya", "Payment failed", "Billing", 5, LocalDateTime.of(2026, 12, 1, 16, 0), false));
        tickets.add(new Ticket(129, "Vijay", "Password reset", "Account", 2, LocalDateTime.of(2026, 12, 1, 16, 15), true));
        tickets.add(new Ticket(130, "Sana", "App not opening", "Technical", 4, LocalDateTime.of(2026, 12, 1, 16, 30), false));

        return tickets;
    }
}