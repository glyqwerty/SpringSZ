package sia.springbootrsocketclientdemo.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.rsocket.RSocketRequester;

import java.net.URI;

@Configuration
public class WebSocketRequestConfiguration {
    private static final Logger logger = LoggerFactory.getLogger(WebSocketRequestConfiguration.class);

    @Bean
    public RSocketRequester rSocketRequester(RSocketRequester.Builder builder){
        return builder.websocket(URI.create("ws://localhost:7000/rsocket"));
    }

    @Bean
    public ApplicationRunner sender(RSocketRequester rSocketRequester){
        return args->rSocketRequester.route("greeting")
                .data("Hello RSocket!")
                .retrieveMono(String.class)
                .subscribe(r->logger.info("Response " + r));
    }

}
