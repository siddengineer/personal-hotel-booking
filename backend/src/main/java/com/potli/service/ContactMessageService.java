package com.potli.service;

import com.potli.dto.ContactMessageRequest;
import com.potli.exception.ResourceNotFoundException;
import com.potli.model.ContactMessage;
import com.potli.repository.ContactMessageRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ContactMessageService {

    private final ContactMessageRepository repository;
    private final EmailServiceInterface emailService;

    public ContactMessageService(ContactMessageRepository repository, EmailServiceInterface emailService) {
        this.repository = repository;
        this.emailService = emailService;
    }

    public ContactMessage createMessage(ContactMessageRequest req) {
        ContactMessage msg = new ContactMessage();
        msg.setName(req.getName());
        msg.setPhone(req.getPhone());
        msg.setEmail(req.getEmail());
        msg.setSubject(req.getSubject());
        msg.setMessage(req.getMessage());
        ContactMessage saved = repository.save(msg);
        emailService.notifyRestaurantOfContact(saved);
        return saved;
    }

    @Transactional(readOnly = true)
    public Page<ContactMessage> getAll(Pageable pageable) { return repository.findAll(pageable); }

    @Transactional(readOnly = true)
    public Page<ContactMessage> getUnread(Pageable pageable) { return repository.findByIsRead(false, pageable); }

    @Transactional(readOnly = true)
    public long countUnread() { return repository.countByIsRead(false); }

    public ContactMessage markAsRead(Long id) {
        ContactMessage msg = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Message not found: " + id));
        msg.setIsRead(true);
        return repository.save(msg);
    }
}
