package com.atom.chat.repository;

import com.atom.chat.model.Plugin;
import com.atom.chat.model.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PluginRepository extends JpaRepository<Plugin, Long> {

    Plugin findByIdAndStatus(Long idPlugin, Status status);

    List<Plugin> findAllByStatus(Status status);

    boolean existsByName(String standardPluginName1);
}
