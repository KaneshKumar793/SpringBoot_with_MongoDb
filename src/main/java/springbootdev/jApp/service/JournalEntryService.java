package springbootdev.jApp.service;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import springbootdev.jApp.entity.JournalEntry;
import springbootdev.jApp.repository.JouralEntryRepository;

import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {


    @Autowired
    private JouralEntryRepository jouralEntryRepository;


    public void saveEntry(JournalEntry journalEntry){

        jouralEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return jouralEntryRepository.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId id){

        return jouralEntryRepository.findById(id);
    }

    public void deleteById(ObjectId id){
        jouralEntryRepository.deleteById(id);
    }
}
