//package sia.springbootrsocketclientdemo.config;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.boot.ApplicationRunner;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.messaging.rsocket.RSocketRequester;
//import reactor.core.publisher.Flux;
//import sia.springbootrsocketclientdemo.domain.GratuityIn;
//
//import java.math.BigDecimal;
//import java.time.Duration;
//
//@Configuration
//public class Stream_StreamConfiguration {
//        private static final Logger logger = LoggerFactory.getLogger(Stream_StreamConfiguration.class);
//
//    @Bean
//    public RSocketRequester rSocketRequester(RSocketRequester.Builder builder){
//        return builder.tcp("localhost",7000);
//    }
//
//
//    @Bean
//    public ApplicationRunner sender(RSocketRequester rSocketRequester) {
//        Flux<GratuityIn> gratuityInFlux =
//                Flux.fromArray(new GratuityIn[] {
//                                new GratuityIn(new BigDecimal(35.50), 18),
//                                new GratuityIn(new BigDecimal(10.00), 15),
//                                new GratuityIn(new BigDecimal(23.25), 20),
//                                new GratuityIn(new BigDecimal(52.75), 18),
//                                new GratuityIn(new BigDecimal(80.00), 15)
//                        })
//                        .delayElements(Duration.ofSeconds(1));
//        return args ->{
//
//            rSocketRequester.route("gratuity")
//                    .data(gratuityInFlux)
//                    .retrieveFlux(Integer.class)
//                    .subscribe(out->logger.info(String.valueOf(out)) );
//            //等待响应
//            Thread.sleep(20000);
//        };
//    }
//
//}
