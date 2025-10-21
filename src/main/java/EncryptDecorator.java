import java.util.Base64;

class EncryptDecorator extends MessageDecorator {
    public EncryptDecorator(Message message) {
        super(message);
    }

    public String text() {
        String plain = super.text();
        return Base64.getEncoder().encodeToString(plain.getBytes());
    }
}