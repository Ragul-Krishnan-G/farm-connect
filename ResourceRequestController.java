package com.farmconnect.requests;

import com.farmconnect.common.NotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class ResourceRequestController {
    private final ResourceRequestRepository repository;

    public ResourceRequestController(ResourceRequestRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ResourceRequest> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResourceRequest findById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("ResourceRequest not found: " + id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResourceRequest create(@Valid @RequestBody ResourceRequest item) {
        return repository.save(item);
    }

    @PutMapping("/{id}")
    public ResourceRequest update(@PathVariable Long id, @Valid @RequestBody ResourceRequest item) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("ResourceRequest not found: " + id);
        }
        item.setId(id);
        return repository.save(item);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("ResourceRequest not found: " + id);
        }
        repository.deleteById(id);
    }
}
