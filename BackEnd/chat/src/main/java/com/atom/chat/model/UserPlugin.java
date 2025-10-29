package com.atom.chat.model;

import com.atom.chat.model.enums.Status;
import com.atom.chat.repository.UserPluginRepository;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;

@Table(name = "user_plugin")
@Entity(name = "user_plugin")
@EqualsAndHashCode(of = "id")
public class UserPlugin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users user;

    @ManyToOne
    @JoinColumn(name = "plugin_id")
    private Plugin plugin;

    private LocalDate purchaseDate;
    private LocalDate renewalDate;
    private LocalDate expirationDate;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "enabled")
    private boolean enabled = true;

    public UserPlugin() {
    }

    // Construtor completo, incluindo 'enabled'
    public UserPlugin(Users user, Plugin plugin, LocalDate purchaseDate, LocalDate renewalDate,
                      LocalDate expirationDate, Status status, boolean enabled) {
        this.user = user;
        this.plugin = plugin;
        this.purchaseDate = purchaseDate;
        this.renewalDate = renewalDate;
        this.expirationDate = expirationDate;
        this.status = status;
        this.enabled = enabled;
    }

    // Sobrecarga sem enabled (assume true)
    public UserPlugin(Users user, Plugin plugin, LocalDate purchaseDate, LocalDate renewalDate,
                      LocalDate expirationDate, Status status) {
        this(user, plugin, purchaseDate, renewalDate, expirationDate, status, true);
    }

    public boolean isValid(){
        return this.getExpirationDate().isAfter(LocalDate.now());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public Plugin getPlugin() {
        return plugin;
    }

    public void setPlugin(Plugin plugin) {
        this.plugin = plugin;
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

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
