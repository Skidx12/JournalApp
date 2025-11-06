package Services;

import Entity.JournalEntry;
import Repositories.JournalEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;


    public boolean saveEntry(JournalEntry myEntry){
        myEntry.setDate(LocalDateTime.now());
        journalEntryRepository.save(myEntry);
        return true;
    }

    public List<JournalEntry> getAll(){
       return journalEntryRepository.findAll();
    }
}
