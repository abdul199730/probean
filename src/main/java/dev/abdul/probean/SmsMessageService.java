package dev.abdul.probean;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@ConditionalOnProperty(name = "app.message.type", havingValue = "sms")

public class SmsMessageService implements MessageService {
    @Override
    public String getMessage() {
        return "📱 SMS message sent at " + LocalDateTime.now();
    }

    @Override
    public String getServiceType() {
        return "SMS";
    }


}
