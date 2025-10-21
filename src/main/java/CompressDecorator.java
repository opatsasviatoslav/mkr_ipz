class CompressDecorator extends MessageDecorator {
    public CompressDecorator(Message message) {
        super(message);
    }

    public String text() {
        String s = super.text();
        return s.replaceAll("\\s+", " ").trim();
    }
}