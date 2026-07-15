package com.bharatbhusan.journalapp.controller;

import com.bharatbhusan.journalapp.entity.JournalEntry;
import com.bharatbhusan.journalapp.service.JournalService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {
//    Map<Long,JournalEntry> journalEntryMap  = new HashMap<>();

    @Autowired
    private JournalService journalService;


    @GetMapping
    public ResponseEntity<JournalEntry> getAll(){
        List<JournalEntry> all = journalService.getAll();
        if(all!=null && !all.isEmpty()){
            return new ResponseEntity(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //Get journal by id
    @GetMapping("/id/{myId}")
    public ResponseEntity<JournalEntry> getById(@PathVariable ObjectId myId){
        Optional<JournalEntry> journalEntry =journalService.getById(myId);
        //Optional<>@
        //Get the JournalEntry is the id is present
        if(journalEntry.isPresent()){
            return new ResponseEntity<>(journalEntry.get(),HttpStatus.OK );
        }
        //if the id is not present it return Not_Found
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    //Creating the Journal Entry
    @PostMapping
    public ResponseEntity<JournalEntry> createJournal(@RequestBody JournalEntry myEntry){
        try{
            myEntry.setDate(LocalDateTime.now());
            journalService.saveEntry(myEntry);
            return new ResponseEntity<>(HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update/{myid}")
    public ResponseEntity<JournalEntry> updateJournal(@PathVariable ObjectId myid, @RequestBody JournalEntry myEntry){
        JournalEntry old = journalService.findById(myid).orElse(null);
//        JournalEntry old = byId.get();
        if(old != null){
            old.setTitle(myEntry.getTitle()!=null && !myEntry.getTitle().equals("") ? myEntry.getTitle() : old.getTitle());
            old.setContent(myEntry.getContent()!=null && !myEntry.getContent().equals("")?myEntry.getContent() : old.getContent());
            journalService.saveEntry(old);
            return new  ResponseEntity<>(HttpStatus.OK);
        }
        else{
            return new  ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    @DeleteMapping("/delete/{myid}")
    public ResponseEntity<?> deleteJournal(@PathVariable ObjectId myid){
            Optional<JournalEntry> byId = journalService.getById(myid);
            if(byId.isPresent()){
                journalService.deleteById(myid);
                return new ResponseEntity<>(HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
