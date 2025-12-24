package sia.springbootrsocketdemo.controller;

import javafx.scene.control.Alert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Mono;

@Controller
public class Request_NoResponseController {
    private final static Logger logger = LoggerFactory.getLogger(Request_NoResponseController.class);
    @MessageMapping("alert")
    public Mono<Void> setAlert(Mono<String> alertMono){
        return alertMono
                .doOnNext(alert -> logger.info("doing something ... " + alert))
                .thenEmpty(Mono.empty());
    }
}
