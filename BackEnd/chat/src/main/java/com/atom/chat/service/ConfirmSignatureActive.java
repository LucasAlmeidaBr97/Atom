package com.atom.chat.service;

import com.atom.chat.model.Signature;
import com.atom.chat.model.Users;
import com.atom.chat.model.enums.Status;
import com.atom.chat.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ConfirmSignatureActive {

    @Autowired
    private UsersRepository usersRepository;

    public boolean verify(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = ((Users) auth.getPrincipal()).getEmail();

        Users user = usersRepository.findByEmailAndStatus(email, Status.ACTIVE);

        if (user == null) return false;

        if (user.getSignature() == null) return false;

        Signature signature = user.getSignature();

        if (signature.getExpirationDate().isBefore(LocalDate.now())) return false;

        return true;

    }

}
