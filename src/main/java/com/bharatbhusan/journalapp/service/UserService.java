package com.bharatbhusan.journalapp.service;

import com.bharatbhusan.journalapp.entity.JournalEntry;
import com.bharatbhusan.journalapp.entity.User;
import com.bharatbhusan.journalapp.repositery.JournalRepositery;
import com.bharatbhusan.journalapp.repositery.UserRepositery;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserService {
    @Autowired
    private UserRepositery userRepositery;


    public Optional<User> findById(ObjectId myId){
        return userRepositery.findById(myId);
    }
    public void saveEntry(User user){
        userRepositery.save(user);
    }
    public List<User> getAll(){
        return userRepositery.findAll();
    }
    public Optional<User> getById(ObjectId myId){
        return userRepositery.findById(myId);
    }
    public ResponseEntity<User> deleteByUserName(String userName){
        userRepositery.deleteByUsername(userName);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    public boolean updateById(String userName){
        userRepositery.deleteByUsername(userName);
        return true;
    }
    public User findByUserName(String user){
        return userRepositery.findByUsername(user);
    }
}
