package com.example.tp_19_service_voiture.controller;

import com.example.tp_19_service_voiture.model.Client;
import com.example.tp_19_service_voiture.model.Voiture;
import com.example.tp_19_service_voiture.repository.VoitureRepository;
import com.example.tp_19_service_voiture.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VoitureController {

    @Autowired
    private VoitureRepository voitureRepository;

    @Autowired
    private ClientService clientService;

    @GetMapping("/voitures")
    public ResponseEntity<List<Voiture>> findAll() {
        try {
            List<Voiture> voitures = voitureRepository.findAll();
            for (Voiture voiture : voitures) {
                voiture.setClient(clientService.clientById(voiture.getIdClient()));
            }
            return ResponseEntity.ok(voitures);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/voitures/{id}")
    public ResponseEntity<Voiture> findById(@PathVariable Long id) {
        try {
            Voiture voiture = voitureRepository.findById(id).orElse(null);
            if (voiture != null) {
                voiture.setClient(clientService.clientById(voiture.getIdClient()));
                return ResponseEntity.ok(voiture);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/voitures/client/{id}")
    public ResponseEntity<List<Voiture>> findByClient(@PathVariable Long id) {
        try {
            Client client = clientService.clientById(id);
            if (client != null) {
                List<Voiture> voitures = voitureRepository.findByIdClient(id);
                for (Voiture voiture : voitures) {
                    voiture.setClient(client);
                }
                return ResponseEntity.ok(voitures);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/voitures")
    public ResponseEntity<Voiture> save(@RequestBody Voiture voiture) {
        try {
            Voiture savedVoiture = voitureRepository.save(voiture);
            savedVoiture.setClient(clientService.clientById(savedVoiture.getIdClient()));
            return ResponseEntity.status(HttpStatus.CREATED).body(savedVoiture);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/voitures/{id}")
    public ResponseEntity<Voiture> update(@PathVariable Long id, @RequestBody Voiture voiture) {
        try {
            if (!voitureRepository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }
            voiture.setId(id);
            Voiture updatedVoiture = voitureRepository.save(voiture);
            updatedVoiture.setClient(clientService.clientById(updatedVoiture.getIdClient()));
            return ResponseEntity.ok(updatedVoiture);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

