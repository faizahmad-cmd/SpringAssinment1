package com.example.FaizAhmad.Question6;

import org.apache.catalina.Engine;
import org.springframework.stereotype.Component;

@Component
public class Car2 {

        private final Engine2 engine2;

        // ✅ Constructor Injection
        public Car2(Engine2 engine2) {
            this.engine2 = engine2;
        }

        public void showDetails() {
            System.out.println("Car is running with: " + engine2.getEngineType();
        }
}
