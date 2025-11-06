package Controller;

import Entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("journal")
public class MainController {

    private Map<String, JournalEntry> journalMap = new HashMap<>();

    @GetMapping("/getAll")
    public Map<String, JournalEntry> getAll(){
        return journalMap;
    }

    @GetMapping("/getOne/{searchId}")
    public JournalEntry getOne(@PathVariable String searchId){
        return journalMap.get(searchId);
    }

    @PostMapping("/newEntry")
    public JournalEntry newJournalEntry(JournalEntry newEntry){
        return journalMap.put(newEntry.getId(),newEntry);
    }

    @PutMapping("/newEntry")
    public JournalEntry updateEntry(JournalEntry updateEntry){
        return journalMap.put(updateEntry.getId(),updateEntry);
    }

    @DeleteMapping("/deleteEntry/{deleteId}")
    public Boolean deleteEntry(@PathVariable String deleteId){
        journalMap.remove(deleteId);
        return true;
    }
}
