package com.chandru.focusflame.service;

import com.chandru.focusflame.model.Activity;
import java.util.List;

public interface ActivityServiceInterface {

    void saveActivity(Activity activity);

    List<Activity> getTodayActivities();

    int getTotalPointsToday();
}
