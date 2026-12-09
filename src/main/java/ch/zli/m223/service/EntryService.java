package ch.zli.m223.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import ch.zli.m223.model.Entry;
import ch.zli.m223.repository.EntryRepository;

@ApplicationScoped
public class EntryService {
    @Inject
    private EntryRepository entryRepository;

    @Transactional
    public Entry createEntry(Entry entry) {
        entryRepository.persist(entry);
        return entry;
    }

    public List<Entry> findAll() {
        return entryRepository.listAll();
    }

    @Transactional
    public void deleteEntry(Long id) {
        boolean deleted = entryRepository.deleteById(id);

        if (!deleted) {
            throw new NotFoundException("Entry not found");
        }
    }

    @Transactional
    public Entry patchEntry(Long id, Entry changes) {
        Entry existing = entryRepository.findById(id);

        if (existing == null) {
            throw new NotFoundException("Entry not found");
        }

        if (changes.getCheckIn() != null) {
            existing.setCheckIn(changes.getCheckIn());
        }

        if (changes.getCheckOut() != null) {
            existing.setCheckOut(changes.getCheckOut());
        }

        return existing;
    }
}
