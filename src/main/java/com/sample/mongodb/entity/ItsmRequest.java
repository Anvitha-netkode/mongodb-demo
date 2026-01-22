package com.sample.mongodb.entity;

//import java.time.Instant;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

//@Document(collection = "itsm_requests")
@Document(collection = "requests")

public class ItsmRequest {
    @Id
    private String id;
    
    @Field("ITSM_Request_Name")
    private String Request_Name;

	private String Description;
   
    private String Status;
    
    private String Category;
    private LocalDateTime Due_Date;
    private String Owner;

    private AuditInfo Created_By;
    private AuditInfo Last_Modified_By;
    
//    @Document(collection = "requests")
//    public class ItsmRequest {
//
//        @Id
//        private String id;
//
//        private String description;
//        private String status;
//        private String category;
//        private LocalDate dueDate;
//
//        // Default values directly at field level
//        private String salesforceId = "";
//        private Boolean success = Boolean.FALSE;
//        private List<String> errors = new ArrayList<>();
//        private LocalDate syncedAt = null;
//
//        // Constructors
//        public ItsmRequest() {
//            // empty constructor for Mongo
//        }
//
//        @PersistenceConstructor
//        public ItsmRequest(String description, String status, String category, LocalDate dueDate) {
//            this.description = description;
//            this.status = status;
//            this.category = category;
//            this.dueDate = dueDate;
//        }
//    }


    // --- Nested Class for Created_By & Last_Modified_By ---
    public static class AuditInfo {
        private String user_name;
        private LocalDateTime timestamp;

        public AuditInfo() {}
        
        public AuditInfo(String user_name, LocalDateTime timestamp) {
            this.user_name = user_name;
            this.timestamp = timestamp;
        }

        public String getUser_name() { return user_name; }
        public void setUser_name(String user_name) { this.user_name = user_name; }

        public LocalDateTime getTimestamp() { return timestamp; }
        public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    }
    
    public String getRequest_Name() { return Request_Name; }
	public void setRequest_Name(String request_Name) { Request_Name = request_Name;	}
	
	public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDescription() { return Description; }
    public void setDescription(String description) { Description = description; }

    public String getStatus() { return Status; }
    public void setStatus(String status) { Status = status; }

    public String getCategory() { return Category; }
    public void setCategory(String category) { Category = category; }

    public LocalDateTime getDue_Date() { return Due_Date; }
    public void setDue_Date(LocalDateTime due_Date) { Due_Date = due_Date; }

    public String getOwner() { return Owner; }
    public void setOwner(String owner) { Owner = owner; }

    public AuditInfo getCreated_By() { return Created_By; }
    public void setCreated_By(AuditInfo created_By) { Created_By = created_By; }

    public AuditInfo getLast_Modified_By() { return Last_Modified_By; }
    public void setLast_Modified_By(AuditInfo last_Modified_By) { Last_Modified_By = last_Modified_By; }

}
//usage of lombok and loggers
//for full name we can just concatinate in dto and process it or use anotherclass to display full name
//single method in controller for CRUD operations for multiple functions or methods handle  internally through service layer
//What to use instead of getters ans setters like return type to setter to avoid constructors
//about circular dependencies what why where
//how to store list in database and their accessing api's
//rest standards for methods input param is one type and output response is other type how to handle but it should present in input param controller
//update method to be modified instead of having every field reduce the fields while updating

//Use Boolean instead of boolean in DB entities.
//
//@PrePersist = JPA lifecycle hook before save.
//
//@PersistenceConstructor = Spring Data constructor for loading objects.
//
//JPA entities need a no-arg constructor, but DTOs can use parameterized ones.
//
//Constructor Injection > Field Injection (cleaner, testable, recommended).


//@Document
//public class User {
//    private final String name;
//    private final String email;
//
//    @PersistenceConstructor
//    public User(String name, String email) {
//        this.name = name;
//        this.email = email;
//    }
//}

//MongoDB → No need to explicitly add a no-args constructor (unless you want extra control).
//
//JPA → Must have a no-args constructor (explicitly written if you added any other constructor).MongoDB → No need to explicitly add a no-args constructor (unless you want extra control).
//
//JPA → Must have a no-args constructor (explicitly written if you added any other constructor).

//🔹 Spring Data MongoDB
//
//Works with documents (BSON), not rows.
//
//Uses reflection to create objects.
//
//If you don’t write any constructor, the compiler automatically provides a default no-args constructor → and that’s enough for Spring Data MongoDB.
//
//You only need @PersistenceConstructor if you have multiple constructors and want Spring to know which one to use when rehydrating objects from Mongo.
//
//🔹 Spring Data JPA (Relational DBs)
//
//Works with entities managed by the JPA provider (like Hibernate).
//
//JPA specification requires a public or protected no-args constructor.
//
//This is because Hibernate (or another JPA provider) needs to instantiate the entity using reflection/proxies.
//
//If you don’t provide it, your app will fail with something like:
//No default constructor for entity...
//
//You can also add additional constructors, but the no-args one is mandatory.

// @PrePersist

//No explicit constructor required; Java adds a no-arg constructor if you don’t.
//
//For custom constructors → mark with @PersistenceConstructor.
//
//MongoDB in Spring uses Spring Data MongoDB, not JPA

//4. In Spring, is it correct to use constructors for entities?
//
//JPA Entities:
//
//Must have a no-args constructor (at least protected) because Hibernate uses reflection/proxies to create instances.
//
//You can also have parameterized constructors for convenience, but never rely only on them.
//
//Spring Data Mongo Entities:
//
//No-args constructor is not strictly required.
//
//You can use @PersistenceConstructor to guide Spring on which constructor to use.
//
//If you omit both no-args and @PersistenceConstructor, Spring may fail to create the object.
//
//👉 Best practice:
//
//Always provide a no-args constructor (at least protected) for entities.
//
//Use parameterized constructors for readability/immutability if needed.
//
//Use @PrePersist for auto-generated values (timestamps, UUIDs, etc.), not constructors.
//
//Always provide a no-args constructor (at least protected) for entities.
//
//Use parameterized constructors for readability/immutability if needed.
//
//Use @PrePersist for auto-generated values (timestamps, UUIDs, etc.), not constructors.
