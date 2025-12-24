package sia.springbootrsocketdemo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;
import sia.springbootrsocketdemo.domain.GratuityIn;


@Controller
public class Stream_StreamController {
    private final static Logger logger = LoggerFactory.getLogger(Request_NoResponseController.class);
    @MessageMapping("gratuity")
    public Flux<Integer> calculate(Flux<GratuityIn> gratuityInFlux){
        return gratuityInFlux.doOnNext(in ->logger.info("Calculating gratuity:" + in))
                .map(i-> 1);
    }
}
