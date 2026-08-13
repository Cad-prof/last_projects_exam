package com.esi.library.cdi;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import java.util.logging.Logger;

@Journalise
@Interceptor
@Priority(Interceptor.Priority.APPLICATION)
public class JournalisationInterceptor {
    private static final Logger LOGGER = Logger.getLogger(JournalisationInterceptor.class.getName());

    @AroundInvoke
    public Object journaliser(InvocationContext context) throws Exception {
        LOGGER.info(() -> "Appel de " + context.getMethod().getDeclaringClass().getSimpleName()
                + "." + context.getMethod().getName());
        return context.proceed();
    }
}
