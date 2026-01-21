package ma.ensa.BeanLifeCycleTP01.configuration;

import org.springframework.stereotype.Component;
import ma.ensa.BeanLifeCycleTP01.service.NotificationService;

@Component
public class NotificationClient {
    private final NotificationService service;
    public NotificationClient(NotificationService service) {

        this.service = service;
        System.out.println("NotificationClient créé");
    }
}