package com.bharatbhusan.journalapp.repositery;

import com.bharatbhusan.journalapp.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;


public interface JournalRepositery extends MongoRepository<JournalEntry, ObjectId> {
}
