package com.example.repository;

import com.example.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// ===============================
// Repository Layer
// This interface talks to the database
// JPA provides all basic CRUD functions automatically
// ===============================

@Repository  // Marks it as a Spring bean for DB operations
public interface UserRepo extends JpaRepository<UserEntity, Long> {

    /*
       We don't need to write any code inside.

       JpaRepository already gives us:
       -----------------------------------
       save(entity)          -> insert/update user
       findAll()             -> get all records
       findById(id)          -> get single record
       deleteById(id)        -> delete record
       count()               -> count rows
       existsById(id)        -> check if user exists
       -----------------------------------

       We will just call these methods in the controller.
     */
}
