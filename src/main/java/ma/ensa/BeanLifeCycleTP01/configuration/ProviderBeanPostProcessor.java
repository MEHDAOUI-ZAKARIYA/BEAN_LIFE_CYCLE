package ma.ensa.BeanLifeCycleTP01.configuration;

import ma.ensa.BeanLifeCycleTP01.service.EmailNotificationService;
import ma.ensa.BeanLifeCycleTP01.service.NotificationService;
import ma.ensa.BeanLifeCycleTP01.service.SmsNotificationService;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;

import java.lang.reflect.Proxy;

public class ProviderBeanPostProcessor implements BeanPostProcessor , EnvironmentAware {

    private Environment environment;

    @Override
    public void setEnvironment(@NonNull Environment environment) {
      this.environment = environment;
    }

    @Override
    public @Nullable Object postProcessBeforeInitialization(@NonNull Object bean, @NonNull String beanName) throws BeansException {

        if(bean instanceof SmsNotificationService sms){
            String gateway = environment.getProperty("notification.gateway");
            sms.setGeteway(gateway);
            System.out.println("Gateway injecte : "+gateway);
        }
        if(bean instanceof EmailNotificationService email){
            String provider = environment.getProperty("notification.provider");
            email.setProvider(provider);
            System.out.println("Gateway injecte : "+provider);
        }


        return bean ;
    }

    @Override
    public Object postProcessAfterInitialization(@NonNull Object bean,@NonNull String beanName) {

        if (bean instanceof NotificationService target) {

            return Proxy.newProxyInstance(
                    target.getClass().getClassLoader(),
                    new Class[]{NotificationService.class},
                    new GestionnaireInvocation(target)
            );
        }

        return bean;
    }
}
