package com.bharatbhusan.journalapp.service;

import com.bharatbhusan.journalapp.entity.JournalEntry;
import com.bharatbhusan.journalapp.repositery.JournalRepositery;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class JournalService {
    @Autowired
    private JournalRepositery journalRepositery;

    public Optional<JournalEntry> findById(ObjectId myId){
        return journalRepositery.findById(myId);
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
    public boolean deleteById(ObjectId myid){
        journalRepositery.deleteById(myid);
        return true;
    }
    public boolean updateById(ObjectId myid){
        journalRepositery.deleteById(myid);
        return true;
    }
}
