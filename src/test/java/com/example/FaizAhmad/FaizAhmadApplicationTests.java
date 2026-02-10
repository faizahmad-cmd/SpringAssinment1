package com.example.FaizAhmad;

import com.example.FaizAhmad.Question3.Client.NotificationClient;
import com.example.FaizAhmad.Question4.Student;
import com.example.FaizAhmad.Question5.PaymentClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FaizAhmadApplicationTests implements CommandLineRunner {

	private final ApplicationContext context;

	@Autowired
	private NotificationClient notificationClient;

	@Autowired
	private PaymentClient paymentClient;

	public FaizAhmadApplicationTests(ApplicationContext context) {
		this.context = context;
	}

	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(FaizAhmadApplicationTests.class);
		app.setWebApplicationType(WebApplicationType.NONE); // Console app
		app.run(args);
	}

	@Override


		public void run (String...args){

			// ----------------- Question 1 -----------------
			System.out.println("----- Question 1: NotificationClient -----");
			notificationClient.notifyUser();

			// ----------------- Question 2 / Question4 -----------------
			System.out.println("\n----- Question 2 / 4: Student Bean -----");
			Student student = context.getBean(Student.class);
			System.out.println("Student ID    : " + student.getId());
			System.out.println("Student Name  : " + student.getName());
			System.out.println("Course        : " + student.getCourse());

			// ----------------- Question 3 / 5 -----------------
			System.out.println("\n----- Question 3 / 5: PaymentClient -----");
			paymentClient.makePayment();

			// ----------------- Tightly Coupled -----------------
			System.out.println("\n----- Tightly Coupled Example -----");
			com.example.FaizAhmad.Question1.TightlyCouple tcApp =
					new com.example.FaizAhmad.Question1.TightlyCouple();
			tcApp.process();

			// ----------------- Loosely Coupled -----------------
			System.out.println("\n----- Loosely Coupled Example -----");
			com.example.FaizAhmad.Question2.LooselyCoupledApp lcApp =
					context.getBean(com.example.FaizAhmad.Question2.LooselyCoupledApp.class);
			lcApp.process();
		}
	}
