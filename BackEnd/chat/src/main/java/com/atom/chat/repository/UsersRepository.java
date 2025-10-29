package com.atom.chat.repository;

import com.atom.chat.model.Users;
import com.atom.chat.model.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {

    UserDetails findByEmail (String email);

    boolean existsByEmail(String email);

    Users findByIdAndStatus(Long idUser, Status status);

    Users findByEmailAndStatus(String email, Status status);
}
