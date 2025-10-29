package com.atom.chat.model;

import com.atom.chat.model.enums.Status;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;

@Table(name = "plugin")
@Entity(name = "plugin")
@EqualsAndHashCode(of = "id")
public class Plugin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(nullable = false)
    private Double price;

    private String localImage;

    private String commandActivate;

    public Plugin() {
    }

    public Plugin(String name, Status status, Double price, String localImage, String commandActivate) {
        this.name = name;
        this.status = status;
        this.price = price;
        this.localImage = localImage;
        this.commandActivate = commandActivate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getLocalImage() {
        return localImage;
    }

    public void setLocalImage(String localImage) {
        this.localImage = localImage;
    }

    public String getCommandActivate() {
        return commandActivate;
    }

    public void setCommandActivate(String commandActivate) {
        this.commandActivate = commandActivate;
    }
}
