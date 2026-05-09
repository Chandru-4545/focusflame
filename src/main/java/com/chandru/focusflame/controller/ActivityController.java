package com.chandru.focusflame.controller;

import com.chandru.focusflame.model.Activity;
import com.chandru.focusflame.service.ActivityServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ActivityController {

    @Autowired
    private ActivityServiceInterface activityService;

    @GetMapping("/")
    public String home(Model model) {
        List<Activity> activities = activityService.getTodayActivities();
        int totalPoints = activityService.getTotalPointsToday();
        int remainingPoints = 100 - totalPoints;

        model.addAttribute("activities", activities);
        model.addAttribute("totalUsed", totalPoints);
        model.addAttribute("remaining", remainingPoints);

        return "index";
    }

    @PostMapping("/log")
    public String logActivity(@ModelAttribute Activity activity) {
        activityService.saveActivity(activity);
        return "redirect:/";
    }
}
