package com.sample.mongodb;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//import org.springframework.boot.CommandLineRunner;
//import org.springframework.context.annotation.Bean;
//import com.sample.mongodb.repository.ItsmRequestRepository;

//import com.sample.mongodb.entity.ItsmRequest;

@SpringBootApplication
public class MongodbDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MongodbDemoApplication.class, args);
	}

//	@Bean
//    CommandLineRunner runner(ItsmRequestRepository repo) {
//        return args -> {
////            // Insert a new Request
////        	ItsmRequest req = new ItsmRequest("Laptop Issue", "Laptop not booting after update");
////            repo.save(req);
////            System.out.println("Object saved: " + req.getRequestName());
////
////            // Fetch all
//            System.out.println("All requests in MongoDB:");
//            repo.findAll().forEach(System.out::println);
//        };
//    }
}
