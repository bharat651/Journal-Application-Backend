package com.bharatbhusan.journalapp.controller;

import com.bharatbhusan.journalapp.entity.JournalEntry;
import com.bharatbhusan.journalapp.entity.User;
import com.bharatbhusan.journalapp.service.JournalService;
import com.bharatbhusan.journalapp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {
//    Map<Long,JournalEntry> journalEntryMap  = new HashMap<>();

    @Autowired
    private JournalService journalService;
    @Autowired
    private UserService userService;

    @GetMapping("/{userName}")
    public ResponseEntity<JournalEntry> getAllJournalEntriesOfUser(@PathVariable String userName){
        User user = userService.findByUserName(userName);
        if(user != null){

            return new ResponseEntity(user.getJournalEntries(),HttpStatus.OK);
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
    @PostMapping("/{userName}")
    public ResponseEntity<JournalEntry> createJournal(@RequestBody JournalEntry myEntry,@PathVariable String userName){
        try{

            journalService.saveEntry(myEntry,userName);

            return new ResponseEntity<>(HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update/{userName}/{myId}")
    public ResponseEntity<JournalEntry> updateJournal(@PathVariable String userName, @PathVariable ObjectId myId, @RequestBody JournalEntry myEntry){
        JournalEntry old = journalService.findById(myId).orElse(null);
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

    @DeleteMapping("/{userName}/{myId}")
    public boolean  deleteJournal(@PathVariable String userName , @PathVariable ObjectId myId){
        journalService.deleteById(userName,myId);
        return true;


    }

}
