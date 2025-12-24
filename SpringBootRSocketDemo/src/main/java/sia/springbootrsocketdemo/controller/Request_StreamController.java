package sia.springbootrsocketdemo.controller;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;

import java.math.BigDecimal;
import java.time.Duration;

@Controller
public class Request_StreamController {
    @MessageMapping("stock/{symbol}")
    public Flux<String> getStockPrice(@DestinationVariable("symbol") String symbol)
    {
        return Flux.interval(Duration.ofSeconds(1))
                .map(i->{
                    BigDecimal price = BigDecimal.valueOf(Math.random()*100);
                    return symbol + price.doubleValue();
                });
    }

}
