package SpringBoot.Task_17.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class MessageConsumer {

    @RabbitListener(queues = "emailQueue")
    public void receiveMessage(String message) {
        System.out.println("Processing message: " + message);
        // Simulate email sending
        try {
            Thread.sleep(3000);
            System.out.println("Email processed for: " + message);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

