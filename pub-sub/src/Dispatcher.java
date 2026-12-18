import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//The goal of this class is to decouple publishing from consumption.
//When a message is published to a topic, each subscriber receives it asynchronously
//— that is, the publisher is not blocked waiting for each subscriber to process the message.

public class Dispatcher {
    private final ExecutorService executorService = Executors.newCachedThreadPool();

    public void dispatch(Subscriber subscriber, Message message) {
        executorService.submit(() -> subscriber.consume(message));
    }

    public void shutdown() {
        executorService.shutdown();
    }
}
