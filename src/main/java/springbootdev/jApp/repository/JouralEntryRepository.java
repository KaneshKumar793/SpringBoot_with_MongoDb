package springbootdev.jApp.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import springbootdev.jApp.entity.JournalEntry;

public interface JouralEntryRepository extends MongoRepository <JournalEntry, ObjectId>{


}
