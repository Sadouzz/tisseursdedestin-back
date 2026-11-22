package com.maister.tisseursdedestin.features.accordparental.repository;

import com.maister.tisseursdedestin.features.accordparental.data.entity.AccordParental;
import com.maister.tisseursdedestin.features.accordparental.data.enums.StatutAccordParental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccordParentalRepository extends JpaRepository<AccordParental, Long> {
    List<AccordParental> findByStatut(StatutAccordParental statut);
}
