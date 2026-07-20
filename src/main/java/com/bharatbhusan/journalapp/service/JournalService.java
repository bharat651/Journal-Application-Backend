package com.bharatbhusan.journalapp.service;

import com.bharatbhusan.journalapp.entity.JournalEntry;
import com.bharatbhusan.journalapp.entity.User;
import com.bharatbhusan.journalapp.repositery.JournalRepositery;
import com.bharatbhusan.journalapp.repositery.UserRepositery;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.beans.Transient;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class JournalService {
    @Autowired
    private JournalRepositery journalRepositery;
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepositery userRepositery;

    public Optional<JournalEntry> findById(ObjectId myId){
        return journalRepositery.findById(myId);
    }

    @Transactional
    public void saveEntry(JournalEntry journalEntry, String userName){
        User user = userService.findByUserName(userName);
        if(user != null){
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry saveEntry = journalRepositery.save(journalEntry);
            //doubt why saveEntery().getId() not work;
            user.getJournalEntries().add(saveEntry);
//            userService.saveEntry(null);
            userService.saveEntry(user);
        }


    }
    public void saveEntry(JournalEntry journalEntry){

        journalRepositery.save(journalEntry);

    }
    public List<JournalEntry> getAll(){
        return journalRepositery.findAll();
    }
    public Optional<JournalEntry> getById(ObjectId myId){
        return journalRepositery.findById(myId);
    }
    public boolean deleteById(String userName , ObjectId myId){
        User user = userService.findByUserName(userName);
        user.getJournalEntries().removeIf(x->x.getId().equals(myId));
        userService.saveEntry(user);
        journalRepositery.deleteById(myId);
        return true;
    }
    public boolean updateById(ObjectId myid){
        journalRepositery.deleteById(myid);
        return true;
    }
}
