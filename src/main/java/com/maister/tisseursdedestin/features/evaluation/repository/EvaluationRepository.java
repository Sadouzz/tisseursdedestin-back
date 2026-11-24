package com.maister.tisseursdedestin.features.evaluation.repository;

import com.maister.tisseursdedestin.features.evaluation.data.entity.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
    List<Evaluation> findByEleveIdOrderByDateEvaluationDesc(Long eleveId);
    List<Evaluation> findByRencontreIdOrderByDateEvaluationDesc(Long rencontreId);
}
