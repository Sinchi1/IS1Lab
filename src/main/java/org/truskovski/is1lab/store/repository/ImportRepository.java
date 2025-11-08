package org.truskovski.is1lab.store.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.truskovski.is1lab.store.entity.ImportStory;

import java.util.Optional;

@Repository
public interface ImportRepository extends CrudRepository<ImportStory,Long> {
}
