import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import java.nio.charset.StandardCharsets;

public class Send {
    private final static String QUEUE_NAME = "ktmt";

    public static void main(String[] argv) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setUri("amqps://obznyraa:EJ8FOda2oC5jC17tbyLmm0knVveaDo9R@chameleon.lmq.cloudamqp.com/obznyraa");
        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {
            channel.queueDeclare(QUEUE_NAME, false, false, false, null);
            String message = "{"
                    + "\"DeviceId\":11,"
                    + "\"packet_no\":126,"
                    + "\"temperature\":30,"
                    + "\"humidity\":60"
                    + "}";
            channel.basicPublish("", QUEUE_NAME, null, message.getBytes(StandardCharsets.UTF_8));
            System.out.println(" [x] Sent '" + message + "'");
        }
    }
}