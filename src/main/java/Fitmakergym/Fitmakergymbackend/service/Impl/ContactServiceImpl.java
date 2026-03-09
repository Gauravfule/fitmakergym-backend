package Fitmakergym.Fitmakergymbackend.service.Impl;

import Fitmakergym.Fitmakergymbackend.entity.ContactUs;
import Fitmakergym.Fitmakergymbackend.repository.ContactRepository;
import Fitmakergym.Fitmakergymbackend.service.ContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;

    @Override
    public ContactUs saveMessage(ContactUs message) {
        return contactRepository.save(message);
    }
}