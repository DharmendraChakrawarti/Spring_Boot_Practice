package practice.dc.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import practice.dc.project.entity.testentity;

@Repository
public interface testrepository extends JpaRepository<testentity, Integer> {

    Optional<testentity> findByName(String name);
}