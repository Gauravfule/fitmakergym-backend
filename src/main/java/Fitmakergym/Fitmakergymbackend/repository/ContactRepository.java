package Fitmakergym.Fitmakergymbackend.repository;

import Fitmakergym.Fitmakergymbackend.entity.ContactUs;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<ContactUs, Long> {
}