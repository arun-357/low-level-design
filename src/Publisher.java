public class Publisher {
    private String name;
    private Broker broker;

    public Publisher(String name, Broker broker) {
        this.name = name;
        this.broker = broker;
    }

    public void publish(String topic, String payload) {
        broker.publish(topic, new Message(payload));
    }
}
