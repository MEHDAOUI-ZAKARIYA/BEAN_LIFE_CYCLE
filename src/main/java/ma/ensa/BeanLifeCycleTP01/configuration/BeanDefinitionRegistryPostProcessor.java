package ma.ensa.BeanLifeCycleTP01.configuration;

import ma.ensa.BeanLifeCycleTP01.service.EmailNotificationService;
import ma.ensa.BeanLifeCycleTP01.service.SmsNotificationService;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;

public class BeanDefinitionRegistryPostProcessor implements org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor, EnvironmentAware {

    private Environment environment;

    @Override
    public void setEnvironment(@NonNull Environment environment) {
        this.environment = environment;
    }

    @Override
    public void postProcessBeanDefinitionRegistry(@NonNull BeanDefinitionRegistry registry) throws BeansException {

        String type = environment.getProperty("notification.type");

        RootBeanDefinition beanDefinition ;

        if ("sms".equalsIgnoreCase(type)){
            beanDefinition = new RootBeanDefinition(SmsNotificationService.class);
        }else{
            beanDefinition = new RootBeanDefinition(EmailNotificationService.class);
        }

        registry.registerBeanDefinition("notificationService", beanDefinition);
        System.out.println("Bean Notification Service enregistre");
    }

    @Override
    public void postProcessBeanFactory(@NonNull ConfigurableListableBeanFactory beanFactory) throws BeansException {
        org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor.super.postProcessBeanFactory(beanFactory);
    }
}
