package sia.springbootrsocketdemo.controller;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Mono;

@Controller
public class Request_ResponseController {
    @MessageMapping("greeting")
    public Mono<String> handleGreeting(Mono<String> greetingMono){
        return greetingMono.doOnNext(greeting-> System.out.println("Received a greeting")).map(greeting->"Hello back to you!");
    }
    @MessageMapping("greeting/{name}")
    public Mono<String> handleGreeting(@DestinationVariable("name") String name, Mono<String> greetingMono){
        return greetingMono.doOnNext(greeting-> System.out.println("Received a "+name+": "+greeting)).map(greeting->"Hello back to "+name);
    }
}
