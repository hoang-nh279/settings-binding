package com.codegym.emailsettings.controller;

import com.codegym.emailsettings.model.Settings;
import com.codegym.emailsettings.service.SettingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/settings")
public class SettingsController {

    @Autowired
    private SettingsService settingsService;

    @GetMapping
    public String showForm(Model model) {
        model.addAttribute("settings", settingsService.getSettings());
        model.addAttribute("languages", new String[]{"English", "Vietnamese", "Japanese", "Chinese"});
        model.addAttribute("pageSizes", new int[]{5, 10, 15, 25, 50, 100});
        return "index"; // load form
    }

    @PostMapping
    public String updateSettings(@ModelAttribute Settings settings, Model model) {
        settingsService.updateSettings(settings);
        model.addAttribute("settings", settings);
        return "result"; // load result page sau khi update
    }

}
