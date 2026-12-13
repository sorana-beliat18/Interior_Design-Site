
package com.sorana.project1;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500",
        "https://interior-design-site.sorana-beliat8.workers.dev"
})
public class ContactMessageController {

    private final ContactMessageRepository repository;

    public ContactMessageController(ContactMessageRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ContactMessage submitMessage(@RequestBody ContactMessage message) {
        return repository.save(message);
    }
}
