package com.portfolio.portfolio_backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.portfolio.portfolio_backend.domain.entity.ContactMessage;
import com.portfolio.portfolio_backend.dto.request.ContactRequest;
import com.portfolio.portfolio_backend.exception.ResourceNotFoundException;
import com.portfolio.portfolio_backend.repository.ContactRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactRepository contactRepository;
    private final EmailService emailService;

    @Transactional
    public ContactMessage submit(ContactRequest req) {
        var msg = ContactMessage.builder()
                .name(req.getName())
                .email(req.getEmail())
                .subject(req.getSubject())
                .message(req.getMessage())
                .build();
        var saved = contactRepository.save(msg);
        emailService.sendContactNotification(saved);
        return saved;
    }

    public List<ContactMessage> getAll() {
        return contactRepository.findAllByOrderByCreatedAtDesc();
    }

    @Transactional
    public ContactMessage markRead(Long id) {
        var msg = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Message not found: " + id));
        msg.setIsRead(true);
        return contactRepository.save(msg);
    }

    public long countUnread() {
        return contactRepository.countByIsReadFalse();
    }
}
