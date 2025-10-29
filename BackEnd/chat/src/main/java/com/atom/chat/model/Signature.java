package com.atom.chat.model;

import com.atom.chat.model.enums.Status;
import com.atom.chat.model.enums.TypeSignature;
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Entity(name = "signature")
@Table(name = "signature")
@EqualsAndHashCode(of = "id")
public class Signature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    @JsonBackReference
    private Users user;
    private LocalDate purchaseDate;
    private LocalDate renewalDate;
    private LocalDate expirationDate;
    @Enumerated(EnumType.STRING)
    private Status status;
    @Enumerated(EnumType.STRING)
    private TypeSignature typeSignature;

    public Signature() {
    }

    public Signature(Users user, LocalDate purchaseDate, LocalDate renewalDate, LocalDate expirationDate, Status status, TypeSignature typeSignature) {
        this.user = user;
        this.purchaseDate = purchaseDate;
        this.renewalDate = renewalDate;
        this.expirationDate = expirationDate;
        this.status = status;
        this.typeSignature = typeSignature;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public LocalDate getRenewalDate() {
        return renewalDate;
    }

    public void setRenewalDate(LocalDate renewalDate) {
        this.renewalDate = renewalDate;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public TypeSignature getTypeSignature() {
        return typeSignature;
    }

    public void setTypeSignature(TypeSignature typeSignature) {
        this.typeSignature = typeSignature;
    }
}
