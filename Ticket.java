
import java.time.LocalDateTime;
import java.util.Objects;

public class Ticket {
    int ticketNumber;
    String user;
    String summary;
    String category;
    int priority;
    LocalDateTime creationTime;
    boolean resolved;

    public Ticket(int ticketNumber, String user,
            String summary, String category,
            int priority, LocalDateTime creationTime,
            boolean resolved) {

        this.ticketNumber = ticketNumber;
        this.user = user;
        this.summary = summary;
        this.category = category;
        this.priority = priority;
        this.creationTime = creationTime;
        this.resolved = resolved;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Ticket)) return false;

        Ticket t = (Ticket) obj;

        return user.equals(t.user) &&
               summary.equalsIgnoreCase(t.summary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, summary.toLowerCase());
    }

    @Override
    public String toString() {
        return "Ticket No: " + ticketNumber +
               ", User: " + user +
               ", Summary: " + summary +
               ", Category: " + category +
               ", Priority: " + priority +
               ", Created: " + creationTime +
               ", Resolved: " + resolved;
    }
}