package com.maister.tisseursdedestin.features.fil.repository;

import com.maister.tisseursdedestin.features.fil.data.entity.Publication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PublicationRepository extends JpaRepository<Publication, Long> {

    List<Publication> findByDeletedFalseOrderByEpingleDescCreatedAtDesc();
}
