package com.example.myFirstSpringBootApp;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface RepositoryFor extends JpaRepository<Details,Integer> {

	Optional<Details> findByName(String name);
}
