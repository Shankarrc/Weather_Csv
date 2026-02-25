package com.weather.service;

import com.weather.model.TemperatureStats;
import com.weather.model.WeatherData;
import com.weather.repository.WeatherDataRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WeatherService {
    private final WeatherDataRepository repository;

    public WeatherService(WeatherDataRepository repository) {
        this.repository = repository;
    }

    public List<WeatherData> getWeatherByMonthOrDate(Integer month, Integer day) {
        if (month != null && day != null) {
            return repository.findByRecordMonthAndRecordDay(month, day);
        } else if (month != null) {
            return repository.findByRecordMonth(month);
        } else {
            return repository.findAll();
        }
    }

    public List<TemperatureStats> getTemperatureStatsForYear(Integer year) {
        List<TemperatureStats> statsList = new ArrayList<>();
        List<WeatherData> yearData = repository.findByRecordYear(year);

        for (int month = 1; month <= 12; month++) {
            int finalMonth = month;
            List<Double> temps = yearData.stream()
                    .filter(w -> w.getRecordMonth() == finalMonth && w.getTemperature() != null)
                    .map(WeatherData::getTemperature)
                    .sorted()
                    .collect(Collectors.toList());

            if (!temps.isEmpty()) {
                double high = temps.get(temps.size() - 1);
                double low = temps.get(0);
                double median;
                if (temps.size() % 2 == 0) {
                    median = (temps.get(temps.size() / 2 - 1) + temps.get(temps.size() / 2)) / 2.0;
                } else {
                    median = temps.get(temps.size() / 2);
                }
                statsList.add(new TemperatureStats(year, month, high, low, median));
            }
        }
        return statsList;
    }
}
