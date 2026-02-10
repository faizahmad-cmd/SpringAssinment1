package com.example.FaizAhmad.Question4;


import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;


@Component
public class Student {

        private int id;
        private String name;
        private String course;

        public Student() {
            this.id = 101;
            this.name = "Faiz Ahmad";
            this.course = "Spring Boot";
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getCourse() {
            return course;
        }

}
