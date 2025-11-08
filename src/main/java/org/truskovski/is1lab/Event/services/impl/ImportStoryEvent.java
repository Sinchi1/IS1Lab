package org.truskovski.is1lab.Event.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.truskovski.is1lab.Event.services.RepositoryServiceInterfaceEvent;
import org.truskovski.is1lab.store.entity.ImportStory;
import org.truskovski.is1lab.store.repository.ImportRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImportStoryEvent implements RepositoryServiceInterfaceEvent<ImportStory, Long> {

    private final ImportRepository repository;

    public List<ImportStory> findAll() {
        return (List<ImportStory>) repository.findAll();
    }

    @Override
    public ImportStory save(ImportStory entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(Long aLong) {
        repository.deleteById(aLong);
    }

    @Override
    public void deleteAll() {
        repository.deleteAll();
    }
}
