public class PrintSubscriber implements Subscriber {
    private final String name;

    public PrintSubscriber(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void consume(Message message) {
        System.out.println(name + " [Print] Received: " + message.getPayload());
    }
}
