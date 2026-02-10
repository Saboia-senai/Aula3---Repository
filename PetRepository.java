package com.example.atividadepet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.atividadepet.entity.Pet;

public interface PetRepository extends JpaRepository<Pet, Long>{

}
