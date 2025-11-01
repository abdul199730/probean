package dev.abdul.probean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.support.GenericWebApplicationContext;

@Configuration
public class WebConfig {
    private final ApplicationContext  applicationContext;

        @Value("${app.message.type}")
        private String messageType;

    public WebConfig(ApplicationContext applicationContext){
        this.applicationContext =applicationContext;
    }

    public void registerMessageService(){
        GenericWebApplicationContext context =(GenericWebApplicationContext) applicationContext;

        //conditionally registery bean based on the message type

        if("email".equalsIgnoreCase(messageType)){
            context.registerBean("messageService", EmailMessageService.class,()->new EmailMessageService());

        } else if ("sms".equalsIgnoreCase(messageType)) {
            context.registerBean("smsService", SmsMessageService.class,()->new SmsMessageService());
        }else{
            throw new IllegalArgumentException("uknown message type: " + messageType);
        }

    }
//    @Bean
//    public  EmailMessageService emailMessageService(){
//
//        return  new EmailMessageService();
//    }



}
