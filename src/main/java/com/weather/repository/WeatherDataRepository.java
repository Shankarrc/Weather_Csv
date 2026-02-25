package com.weather.repository;

import com.weather.model.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {
    List<WeatherData> findByRecordMonthAndRecordDay(Integer month, Integer day);

    List<WeatherData> findByRecordMonth(Integer month);

    List<WeatherData> findByRecordYearAndRecordMonth(Integer year, Integer month);

    List<WeatherData> findByRecordYear(Integer year);
}
