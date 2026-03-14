package com.example.car;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class CarController {

    @Autowired
    private CarRepository carRepository;

    // Crea una nuova Car
    @PostMapping
    public ResponseEntity<Car> createCar(@RequestBody Car car) {
        Car savedCar = carRepository.save(car);
        return ResponseEntity.ok(savedCar);
    }

    // Restituisce la lista di tutte le Car
    @GetMapping
    public ResponseEntity<List<Car>> getAllCars() {
        return ResponseEntity.ok(carRepository.findAll());
    }

    // Restituisce una singola Car, 404 se non esiste
    @GetMapping("/{id}")
    public ResponseEntity<Car> getCarById(@PathVariable Long id) {
        if (!carRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        Car car = carRepository.findById(id).get();
        return ResponseEntity.ok(car);
    }

    // Aggiorna solo il 'type' passando un query param (?type=SUV), 404 se non esiste
    @PatchMapping("/{id}")
    public ResponseEntity<Car> updateCarType(
            @PathVariable Long id,
            @RequestParam CarType type) {

        if (!carRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        Car car = carRepository.findById(id).get();
        car.setType(type);
        return ResponseEntity.ok(carRepository.save(car));
    }

    // Cancella una Car specifica, 404 se non esiste
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable Long id) {
        if (!carRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        carRepository.deleteById(id);
        return ResponseEntity.noContent().build(); // Ritorna 204 No Content
    }

    // Cancella tutte le Cars
    @DeleteMapping
    public ResponseEntity<Void> deleteAllCars() {
        carRepository.deleteAll();
        return ResponseEntity.noContent().build();
    }
}