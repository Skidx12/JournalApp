package Controller;

import Entity.JournalEntry;
import Services.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("journal")
public class JournalController {

    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping("/getAll")
    public List<JournalEntry> getAll(){
        return journalEntryService.getAll();
    }

    @GetMapping("/getOne/{searchId}")
    public JournalEntry getOne(@PathVariable String searchId){

        return journalMap.get(searchId);
    }

    @PostMapping("/newEntry")
    public void newJournalEntry(JournalEntry newEntry){
        journalEntryService.saveEntry(newEntry);
    }

    @PutMapping("/newEntry")
    public JournalEntry updateEntry(JournalEntry updateEntry){
    }

    @DeleteMapping("/deleteEntry/{deleteId}")
    public Boolean deleteEntry(@PathVariable Long deleteId){

        return true;
    }
}
