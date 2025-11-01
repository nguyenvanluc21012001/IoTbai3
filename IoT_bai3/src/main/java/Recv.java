import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

public class Recv {
    private final static String QUEUE_NAME = "ktmt";

    public static void main(String[] argv) throws Exception {
        // Tạo kết nối đến RabbitMQ Cloud (CloudAMQP)
        ConnectionFactory factory = new ConnectionFactory();
        factory.setUri("amqps://obznyraa:EJ8FOda2oC5jC17tbyLmm0knVveaDo9R@chameleon.lmq.cloudamqp.com/obznyraa");

        // Tạo kết nối và kênh
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        // Đảm bảo hàng đợi (queue) tồn tại
        channel.queueDeclare(QUEUE_NAME, false, false, false, null);
        System.out.println(" [*] Waiting for messages. To exit press CTRL+C");

        // Khi có tin nhắn đến, callback này sẽ được gọi
        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            System.out.println(" [x] Received '" + message + "'");
        };

        // Bắt đầu tiêu thụ tin nhắn
        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> { });
    }
}