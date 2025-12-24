//package sia.springbootrsocketclientdemo.config;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.boot.ApplicationRunner;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.messaging.rsocket.RSocketRequester;
//
//@Configuration
//public class Request_StreamConfiguration {
//    private static final Logger logger = LoggerFactory.getLogger(Request_StreamConfiguration.class);
//
//    @Bean
//    public RSocketRequester rSocketRequester(RSocketRequester.Builder builder){
//        return builder.tcp("localhost",7000);
//    }
//
//
//    @Bean
//    public ApplicationRunner sender(RSocketRequester rSocketRequester) {
//        return args ->{
//            System.out.println("sender");
//
//            rSocketRequester.route("stock/{symbol}","亚历山大")
//                    .data("Hello Rsokcet")
//                    .retrieveFlux(String.class)
//                    .doOnNext(s->logger.info(s))
//                    .subscribe( );
//            //等待响应
//            Thread.sleep(20000);
//        };
//    }
//}
