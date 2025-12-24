package sia.springbootrsocketclientdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.messaging.rsocket.RSocketRequester;

@SpringBootApplication
public class SpringBootRSocketClientDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootRSocketClientDemoApplication.class, args);
    }

}
