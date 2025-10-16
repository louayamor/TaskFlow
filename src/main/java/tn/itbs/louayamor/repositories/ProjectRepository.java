package tn.itbs.louayamor.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tn.itbs.louayamor.models.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
}
