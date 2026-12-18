public class LoggingSubscriber implements Subscriber {
    private final String name;

    public LoggingSubscriber(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void consume(Message message) {
        System.out.println(name + " [Log] Received: " + message.getPayload());
    }
}
