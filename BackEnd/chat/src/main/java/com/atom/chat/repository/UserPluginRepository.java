package com.atom.chat.repository;

import com.atom.chat.model.Plugin;
import com.atom.chat.model.UserPlugin;
import com.atom.chat.model.Users;
import com.atom.chat.model.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserPluginRepository extends JpaRepository<UserPlugin, Long> {
    List<UserPlugin> findByUserIdAndStatus(Long idUser, Status status);

    UserPlugin findByIdAndStatus(Long id, Status status);

    List<UserPlugin> findByUserEmail(String email);

    UserPlugin findByUserIdAndPluginId(Long idPlugin, Long idPlugin1);

    UserPlugin findByUserAndPlugin(Users user, Plugin plugin);

    List<UserPlugin> findByUserId(Long userId);

    UserPlugin findByUserIdAndStatusAndEnabled(Long userId, Status status, boolean enabled);

    UserPlugin findByUserIdAndPluginNameContains(Long id, String contains);
}
