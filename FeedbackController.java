package com.farmconnect.feedback;

import com.farmconnect.common.NotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {
    private final FeedbackRepository repository;

    public FeedbackController(FeedbackRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Feedback> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Feedback findById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Feedback not found: " + id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Feedback create(@Valid @RequestBody Feedback item) {
        return repository.save(item);
    }

    @PutMapping("/{id}")
    public Feedback update(@PathVariable Long id, @Valid @RequestBody Feedback item) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Feedback not found: " + id);
        }
        item.setId(id);
        return repository.save(item);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Feedback not found: " + id);
        }
        repository.deleteById(id);
    }
}
