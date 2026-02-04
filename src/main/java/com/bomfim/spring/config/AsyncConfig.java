package com.bomfim.spring.config;

import org.jspecify.annotations.NonNull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.AsyncTaskExecutor;
import org.springframework.core.task.VirtualThreadTaskExecutor;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

@Configuration
@EnableAsync
public class AsyncConfig {

    @Bean("asyncExecutor")
    public AsyncTaskExecutor customTaskExecutor() {
        return new ContextAwareVirtualThreadTaskExecutor();
    }

    public static class ContextAwareRunnable implements Runnable {

        final Runnable task;
        private final RequestAttributes context;

        ContextAwareRunnable(Runnable task, RequestAttributes context) {
            this.task = task;
            this.context = context;
        }

        @Override
        public void run() {
            if (context != null) {
                RequestContextHolder.setRequestAttributes(context, true);
            }


            try {
                task.run();
            } finally {
                RequestContextHolder.resetRequestAttributes();
            }
        }
    }

    private static class ContextAwareVirtualThreadTaskExecutor extends VirtualThreadTaskExecutor {
        public ContextAwareVirtualThreadTaskExecutor() {
            super("MyCustomAsync");
        }

        @Override
        public void execute(@NonNull Runnable task) {
            super.execute(new ContextAwareRunnable(task, RequestContextHolder.currentRequestAttributes()));
        }
    }
}
