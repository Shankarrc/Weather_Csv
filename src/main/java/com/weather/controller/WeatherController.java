package com.weather.controller;

import com.weather.model.TemperatureStats;
import com.weather.model.WeatherData;
import com.weather.service.WeatherService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping
    public List<WeatherData> getWeatherDetails(
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Integer day) {
        return weatherService.getWeatherByMonthOrDate(month, day);
    }

    @GetMapping("/temperature-stats")
    public List<TemperatureStats> getTemperatureStats(@RequestParam Integer year) {
        return weatherService.getTemperatureStatsForYear(year);
    }
}
