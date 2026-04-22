package SpringBoot.Task_17.async;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AsyncService {

    @Async
    public void sendEmail(String email) {
        try {
            Thread.sleep(5000);
            System.out.println("Email sent to: " + email);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

