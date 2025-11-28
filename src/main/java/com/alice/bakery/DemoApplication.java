package com.alice.bakery;

import com.alice.bakery.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    private final ApplicationContext ctx;

    public DemoApplication(ApplicationContext ctx) {
        this.ctx = ctx;
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("\n[APP] Starting Alice's Bakery demo...\n");

        // Trigger order simulation that exercises all studied features
        OrderService orderService = ctx.getBean(OrderService.class);

        orderService.placeOrder("John", "chocolate");
        orderService.placeOrder("Maya", "strawberry");
        orderService.placeOrder("Liam", "limited");
        orderService.placeOrder("Olivia", "default");

        orderService.printOrderSummary();

        System.out.println("\n[APP] Demo finished. Press Ctrl+C to stop and observe @PreDestroy logs.\n");
    }
}
