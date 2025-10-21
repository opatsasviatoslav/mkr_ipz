public class ChatDemo {
    public static void main(String[] args) throws Exception {
        Message base = new SimpleMessage("  Hello   world!   This is   a    test message.  ");

        System.out.println("Original:");
        System.out.println(base.text());
        System.out.println();

        Message step1 = new CompressDecorator(base);
        System.out.println("After compress:");
        System.out.println(step1.text());
        System.out.println();

        Message step2 = new EncryptDecorator(step1);
        System.out.println("After encrypt (Base64):");
        System.out.println(step2.text());
        System.out.println();

        Message step3 = new TimestampDecorator(step2);
        System.out.println("After add timestamp:");
        System.out.println(step3.text());
        System.out.println();

        Message step4 = new AuthorDecorator(step3, "IO-45 Opatsa Sviatoslav");
        System.out.println("After add author:");
        System.out.println(step4.text());
        System.out.println();

        Message alt = new AuthorDecorator(new TimestampDecorator(new EncryptDecorator(base)), "IO-45 Opatsa Sviatoslav");
        System.out.println("Alternative order (encrypt -> timestamp -> author):");
        System.out.println(alt.text());
    }
}