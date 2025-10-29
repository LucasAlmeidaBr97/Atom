package com.atom.chat.model.dto;

import com.atom.chat.model.Plugin;
import com.atom.chat.model.enums.Status;

public class UserPluginDTO {
    private Plugin plugin;
    private boolean enable;
    private Status status;

    public UserPluginDTO(Plugin plugin, boolean enable, Status status) {
        this.plugin = plugin;
        this.enable = enable;
        this.status = status;
    }

    // getters e setters
    public Plugin getPlugin() {
        return plugin;
    }

    public void setPlugin(Plugin plugin) {
        this.plugin = plugin;
    }

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}

