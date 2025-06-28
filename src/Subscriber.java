public interface Subscriber {
    String getName();
    void consume(Message message);
}
