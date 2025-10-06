package springbootdev.jApp.controller;

import org.springframework.web.bind.annotation.*;
import springbootdev.jApp.entity.JournalEntry;
import java.util.*;

@RestController
@RequestMapping("/journal")
public class journalEntryController {

    private Map<Long, JournalEntry> journalEntries = new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAll() {
        return new ArrayList<>(journalEntries.values());
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry) {
        journalEntries.put(myEntry.getId(), myEntry);
        return true;
    }

    @GetMapping("id/{myId}")
    public JournalEntry getJournalById( @PathVariable Long  myId){
       return   journalEntries.get(myId);
    }

    @DeleteMapping("id/{myId}")
    public JournalEntry deleteJournalById( @PathVariable Long  myId){
        return   journalEntries.remove(myId);
    }

    @PutMapping("/id{id}")
    public JournalEntry updateJournalEntryById(@PathVariable Long id, @RequestBody JournalEntry myEntry){

        return journalEntries.put(id, myEntry);
    }
}

