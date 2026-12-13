package org.example.repository;

import org.example.domain.Registration;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class RegistrationRepository {

    private static final List<Registration> registrations = new ArrayList<>();
    private static long nextId = 1;

    static {
        registrations.add(new Registration(nextId++, 1L, 1L, LocalDate.of(2026, 1, 10), "APPROVED"));
        registrations.add(new Registration(nextId++, 1L, 2L, LocalDate.of(2026, 1, 11), "PENDING"));
        registrations.add(new Registration(nextId++, 2L, 3L, LocalDate.of(2026, 1, 12), "APPROVED"));
        registrations.add(new Registration(nextId++, 3L, 1L, LocalDate.of(2026, 1, 13), "APPROVED"));
    }

    public List<Registration> findAll() {
        return new ArrayList<>(registrations);
    }

    public Optional<Registration> findById(Long id) {
        return registrations.stream().filter(r -> r.getId().equals(id)).findFirst();
    }

    public boolean existsById(Long id) {
        return findById(id).isPresent();
    }

    public Registration save(Registration registration) {
        registration.setId(nextId++);
        registrations.add(registration);
        return registration;
    }

    public Registration saveWithId(Long id, Registration registration) {
        if (existsById(id)) {
            throw new IllegalArgumentException("Registration with id " + id + " already exists");
        }
        registration.setId(id);
        registrations.add(registration);
        if (id >= nextId) {
            nextId = id + 1;
        }
        return registration;
    }

    public Optional<Registration> update(Long id, Registration updated) {
        for (int i = 0; i < registrations.size(); i++) {
            if (registrations.get(i).getId().equals(id)) {
                updated.setId(id);
                registrations.set(i, updated);
                return Optional.of(updated);
            }
        }
        return Optional.empty();
    }

    public boolean deleteById(Long id) {
        return registrations.removeIf(r -> r.getId().equals(id));
    }
}
