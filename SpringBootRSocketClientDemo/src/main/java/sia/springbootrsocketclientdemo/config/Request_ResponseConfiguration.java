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
//public class Request_ResponseConfiguration {
//    private static final Logger logger = LoggerFactory.getLogger(Request_ResponseConfiguration.class);
//    @Bean
//    public RSocketRequester rSocketRequester(RSocketRequester.Builder builder){
//        return builder.tcp("localhost",7000);
//    }
//
//    @Bean
//    public ApplicationRunner sender(RSocketRequester rSocketRequester) throws InterruptedException {
//        return args ->{
//            System.out.println("sender");
//
//            rSocketRequester.route("greeting")
//                    .data("Hello Rsokcet")
//                    .retrieveMono(String.class)
//                    .subscribe(response-> System.out.println("Got a response " + response));
//            //等待响应
//            Thread.sleep(2000);
//        };
//    }
//
//    @Bean
//    public ApplicationRunner senderStep(RSocketRequester rSocketRequester) throws InterruptedException {
//        return args ->{
//            System.out.println("senderStep");
//
//            rSocketRequester.route("greeting")
//                    .data("Hello Rsokcet")
//                    .retrieveMono(String.class)
//                    //数据到达时的回调
//                    .doOnNext(res->logger.info("Response received:{}",res))
//                    //错误发生时的回调
//                    .doOnError(err->logger.info("Error:{}",err.getMessage()))
//                    // 请求完成时的回调（无论成功失败）
//                    .doOnTerminate(()->logger.info("请求处理完成"))
//                    // 请求成功完成时的回调
//                    .doOnSuccess(response ->
//                            logger.info("请求成功完成"))
//                    .subscribe()
//                    ;
//            //等待响应
////            Thread.sleep(2000);
//        };
//    }
//
//
//    @Bean
//    public ApplicationRunner senderParam(RSocketRequester rSocketRequester) throws InterruptedException {
//        return args ->{
//            System.out.println("senderParam");
//            String who = "GLY";
//            rSocketRequester.route("greeting/{name}",who)
//                    .data("Hello Rsokcet")
//                    .retrieveMono(String.class)
//                    .subscribe(response-> System.out.println("Got a response " + response));
//            //等待响应
//            Thread.sleep(2000);
//        };
//
//    }
//}
