package com.maister.tisseursdedestin.features.jerejef.repository;

import com.maister.tisseursdedestin.features.jerejef.data.entity.CarteJerejef;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarteJerejefRepository extends JpaRepository<CarteJerejef, Long> {
    List<CarteJerejef> findAllByOrderByDateEnvoiDesc();

    List<CarteJerejef> findByIntervenantNomContainingIgnoreCaseOrderByDateEnvoiDesc(String intervenantNom);
}
