package com.example.spring_la_mia_pizzeria_security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.spring_la_mia_pizzeria_security.repository.OfferRepository;
import com.example.spring_la_mia_pizzeria_security.model.Offer;
import java.util.List;
import com.example.spring_la_mia_pizzeria_security.model.Pizza;
import java.util.Optional;

@Service
public class OfferService {
    @Autowired
    private OfferRepository offerRepository;

    public List<Offer> findAll() {
        return offerRepository.findAll();
    }

    public Offer getById(Integer id) {
        return offerRepository.findById(id).get();
    }

    public Optional<Offer> findById(Integer id) {
        return offerRepository.findById(id);
    }

    public Offer create(Offer offer) {
        return offerRepository.save(offer);
    }

    public Offer update(Offer offer) {
        return offerRepository.save(offer);
    }

    public void delete(Offer offer) {
        offerRepository.delete(offer);
    }

    public void deleteById(Integer id) {
        Offer offer = offerRepository.findById(id).get();
        delete(offer);
    }

    public Boolean exists(Pizza pizza) {
        return offerRepository.existsById(pizza.getId());
    }

    public Boolean existsById(Integer id) {
        return offerRepository.existsById(id);
    }
}
