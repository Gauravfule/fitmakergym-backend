package Fitmakergym.Fitmakergymbackend.service;

import Fitmakergym.Fitmakergymbackend.entity.ContactUs;

public interface ContactService {
    ContactUs saveMessage(ContactUs message);
}