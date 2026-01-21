package ma.ensa.BeanLifeCycleTP01.service;

public class SmsNotificationService implements NotificationService{

    private String gateway;

    public void setGeteway(String gateway) {
        this.gateway = gateway;
    }

    @Override
    public void notify(String message) {
        System.out.println("[" + gateway + "] " + message);
    }
}
