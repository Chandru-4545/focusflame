package com.chandru.focusflame.service;

import com.chandru.focusflame.model.Activity;
import com.chandru.focusflame.repository.ActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ActivityServiceImpl implements ActivityServiceInterface {

    @Autowired
    private ActivityRepository activityRepository;

    @Override
    public void saveActivity(Activity activity) {
        activity.setDate(LocalDate.now());
        activityRepository.save(activity);
    }

    @Override
    public List<Activity> getTodayActivities() {
        return activityRepository.findByDate(LocalDate.now());
    }

    @Override
    public int getTotalPointsToday() {
        int total = getTodayActivities()
            .stream()
            .mapToInt(Activity::getPointsUsed)
            .sum();

        System.out.println("Total points used today: " + total);
        return total;
    }

}
