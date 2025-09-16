package com.codegym.emailsettings.service;

import com.codegym.emailsettings.model.Settings;
import org.springframework.stereotype.Service;

@Service
public class SettingsService {
    private Settings settings = new Settings("English", 25, false, "Thor\nKing, Asgard");
    public Settings getSettings() {
        return settings;
    }
    public void updateSettings(Settings newSettings){
        this.settings = newSettings;
    }

}
