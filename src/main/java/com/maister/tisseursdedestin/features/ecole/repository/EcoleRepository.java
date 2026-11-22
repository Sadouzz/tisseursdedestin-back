package com.maister.tisseursdedestin.features.ecole.repository;

import com.maister.tisseursdedestin.features.ecole.data.entity.Ecole;
import com.maister.tisseursdedestin.features.ecole.data.enums.StatutValidationEcole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EcoleRepository extends JpaRepository<Ecole, Long> {
    List<Ecole> findByStatutValidation(StatutValidationEcole statutValidation);
}
