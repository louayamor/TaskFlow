package tn.itbs.louayamor.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tn.itbs.louayamor.models.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
