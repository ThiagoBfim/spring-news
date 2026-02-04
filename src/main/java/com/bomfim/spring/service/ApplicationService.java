package com.bomfim.spring.service;

import com.bomfim.spring.model.Application;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.resilience.annotation.ConcurrencyLimit;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class ApplicationService {

    private final HttpServletRequest httpServletRequest;

    public ApplicationService(HttpServletRequest httpServletRequest) {
        this.httpServletRequest = httpServletRequest;
    }

    @Async("asyncExecutor")
    @ConcurrencyLimit(100)
    public CompletableFuture<List<Application>> findAll() {
        System.out.println(httpServletRequest.getHeader("X-Version"));
        return getApplication();
    }

    @Async("asyncExecutor")
    public CompletableFuture<List<Application>> findAllWithoutLimit() {
        System.out.println(httpServletRequest.getHeader("X-Version"));
        return getApplication();
    }

    private CompletableFuture<List<Application>> getApplication() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        Application application = new Application(getThreadName(), Thread.currentThread().threadId(), Thread.currentThread().isVirtual() ? true : null);
        if (Boolean.FALSE.equals(application.isVirtualThread())) {
            System.out.println("Not virtual thread");
        }
        return CompletableFuture.completedFuture(List.of(application));
    }

    private static String getThreadName() {
        Thread currentThread = Thread.currentThread();
        String threadName = currentThread.isVirtual()
                ? "VThread[#" + currentThread.getName() + "]"
                : currentThread.getName();
        String currentTime = LocalTime.now()
                .format(DateTimeFormatter.ofPattern("HH:mm:ss.SSS"));
        System.out.printf("%s %-12s\n", currentTime, threadName);
        return threadName;
    }
}
