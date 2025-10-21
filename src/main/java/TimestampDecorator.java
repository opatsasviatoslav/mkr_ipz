import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class TimestampDecorator extends MessageDecorator {
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm:ss dd-MM-yyyy");

    public TimestampDecorator(Message message) {
        super(message);
    }

    public String text() {
        String s = super.text();
        String ts = LocalDateTime.now().format(fmt);
        return s + " [" + ts + "]";
    }
}