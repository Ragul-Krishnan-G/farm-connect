package com.farmconnect.livestock;

import com.farmconnect.common.NotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livestock")
public class LivestockController {
    private final LivestockRepository repository;

    public LivestockController(LivestockRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Livestock> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Livestock findById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Livestock not found: " + id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Livestock create(@Valid @RequestBody Livestock item) {
        return repository.save(item);
    }

    @PutMapping("/{id}")
    public Livestock update(@PathVariable Long id, @Valid @RequestBody Livestock item) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Livestock not found: " + id);
        }
        item.setId(id);
        return repository.save(item);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Livestock not found: " + id);
        }
        repository.deleteById(id);
    }
}
