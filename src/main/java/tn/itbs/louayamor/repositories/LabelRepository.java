package tn.itbs.louayamor.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tn.itbs.louayamor.models.Label;

@Repository
public interface LabelRepository extends JpaRepository<Label, Long> {
}
