class AuthorDecorator extends MessageDecorator {
    private final String author;

    public AuthorDecorator(Message message, String author) {
        super(message);
        this.author = author;
    }

    public String text() {
        String s = super.text();
        return s + " - " + author;
    }
}