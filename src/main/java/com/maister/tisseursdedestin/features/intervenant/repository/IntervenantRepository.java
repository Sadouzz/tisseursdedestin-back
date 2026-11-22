package com.maister.tisseursdedestin.features.intervenant.repository;

import com.maister.tisseursdedestin.features.intervenant.data.entity.Intervenant;
import com.maister.tisseursdedestin.features.intervenant.data.enums.StatutValidationIntervenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IntervenantRepository extends JpaRepository<Intervenant, Long> {
    List<Intervenant> findByStatutValidation(StatutValidationIntervenant statutValidation);
}
