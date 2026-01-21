package ma.ensa.BeanLifeCycleTP01.configuration;

import ma.ensa.BeanLifeCycleTP01.service.NotificationService;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class GestionnaireInvocation implements InvocationHandler {

    private final NotificationService target;

    public GestionnaireInvocation(NotificationService target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        System.out.println("Avant appel : " + method.getName());
        Object result = method.invoke(target, args);
        System.out.println("Après appel : " + method.getName());
        return result;
    }
}
