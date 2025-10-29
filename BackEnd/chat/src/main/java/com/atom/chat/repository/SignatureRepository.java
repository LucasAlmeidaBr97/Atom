package com.atom.chat.repository;

import com.atom.chat.model.Signature;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface SignatureRepository extends JpaRepository<Signature, Long> {

    Optional<Signature> findByUserEmail(String email);

}
