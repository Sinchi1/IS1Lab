package org.truskovski.is1lab.Query.Service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.truskovski.is1lab.Query.Service.RepositoryServiceInterface;
import org.truskovski.is1lab.store.entity.ImportStory;
import org.truskovski.is1lab.store.repository.ImportRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImportStoryServiceQuery implements RepositoryServiceInterface<ImportStory, Long> {

    private final ImportRepository importRepository;

    public ImportStory findById(Long aLong) {
        return  importRepository.findById(aLong).orElse(null);
    }

    public List<ImportStory> findAll() {
        return  (List<ImportStory>) importRepository.findAll();
    }
}
