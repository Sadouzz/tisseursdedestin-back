package com.maister.tisseursdedestin.features.rencontre.repository;

import com.maister.tisseursdedestin.features.rencontre.data.entity.Rencontre;
import com.maister.tisseursdedestin.features.rencontre.data.enums.StatutRencontre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RencontreRepository extends JpaRepository<Rencontre, Long> {
    List<Rencontre> findByStatutValidation(StatutRencontre statutValidation);
}
