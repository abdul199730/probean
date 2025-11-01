package dev.abdul.probean;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
//@Primary
@ConditionalOnProperty(name = "app.message.type", havingValue = "email")
public class EmailMessageService implements MessageService {
    @Override
    public String getMessage() {
        return "📩 email message sent at " + LocalDateTime.now();
    }

    @Override
    public String getServiceType() {
        return "EMAIL";
    }


}
