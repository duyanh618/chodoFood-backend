package com.chodofood;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController  // THÊM cái này để test
public class MainApplication {
    
    public static void main(String[] args) {
        System.out.println("🚀 ========= STARTING CHODOFOOD =========");
        
        ApplicationContext ctx = SpringApplication.run(MainApplication.class, args);
        
        // DEBUG: List tất cả beans
        System.out.println("=== BEANS REGISTERED ===");
        String[] beanNames = ctx.getBeanDefinitionNames();
        
        int controllerCount = 0;
        for (String beanName : beanNames) {
            if (beanName.toLowerCase().contains("controller")) {
                System.out.println("✅ CONTROLLER FOUND: " + beanName);
                controllerCount++;
            }
        }
        
        System.out.println("=== TOTAL CONTROLLERS: " + controllerCount + " ===");
        System.out.println("=== TOTAL BEANS: " + beanNames.length + " ===");
        
        // Test nếu không có controller
        if (controllerCount == 0) {
            System.out.println("❌ WARNING: No controllers found!");
            System.out.println("❌ Component scan may not be working!");
        }
    }
    
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
    
    // THÊM endpoint ngay trong Main class để test
    @GetMapping("/api/main-test")
    public String mainTest() {
        return "MainApplication controller is WORKING!";
    }
    
    @GetMapping("/ping")
    public String ping() {
        return "pong-from-main";
    }
}