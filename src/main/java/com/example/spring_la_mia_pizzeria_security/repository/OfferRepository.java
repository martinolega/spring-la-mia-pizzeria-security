package com.example.spring_la_mia_pizzeria_security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.spring_la_mia_pizzeria_security.model.Offer;

public interface OfferRepository extends JpaRepository<Offer, Integer> {

}
