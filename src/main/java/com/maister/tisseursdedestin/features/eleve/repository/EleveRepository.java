package com.maister.tisseursdedestin.features.eleve.repository;

import com.maister.tisseursdedestin.features.eleve.data.entity.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EleveRepository extends JpaRepository<Eleve, Long> {
}
