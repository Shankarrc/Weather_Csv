package com.weather.loader;

import com.weather.model.WeatherData;
import com.weather.repository.WeatherDataRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
public class CsvDataLoader implements CommandLineRunner {

    private final WeatherDataRepository repository;

    @Value("${app.weather.csv.path:weather_data.csv}")
    private String csvPath;

    public CsvDataLoader(WeatherDataRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (repository.count() > 0) {
            System.out.println("Database already.");
            return;
        }

        Path path = Paths.get(csvPath);
        if (!Files.exists(path)) {
            System.out.println("CSV file not found " + path.toAbsolutePath() + ". Skip loading.");
            return;
        }

        System.out.println("Loading data from " + path.toAbsolutePath() + "...");
        List<WeatherData> batch = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HH:mm");

        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;
            boolean headerSkipped = false;
            while ((line = br.readLine()) != null) {
                if (!headerSkipped) {
                    headerSkipped = true;
                    continue;
                }

                String[] parts = line.split(",", -1);
                if (parts.length < 12)
                    continue;

                try {
                    String datetimeStr = parts[0].trim();
                    if (datetimeStr.isEmpty())
                        continue;

                    LocalDateTime recordTime = LocalDateTime.parse(datetimeStr, formatter);

                    WeatherData data = new WeatherData();
                    data.setRecordTime(recordTime);
                    data.setRecordYear(recordTime.getYear());
                    data.setRecordMonth(recordTime.getMonthValue());
                    data.setRecordDay(recordTime.getDayOfMonth());

                    data.setConditions(parts[1].trim());

                    String humStr = parts[6].trim();
                    if (!humStr.isEmpty() && !humStr.equals("N/A")) {
                        data.setHumidity(Double.parseDouble(humStr));
                    }

                    String preStr = parts[8].trim();
                    if (!preStr.isEmpty() && !preStr.equals("N/A")) {
                        double pre = Double.parseDouble(preStr);
                        if (pre != -9999.0) {
                            data.setPressure(pre);
                        }
                    }

                    String tempStr = parts[11].trim();
                    if (!tempStr.isEmpty() && !tempStr.equals("N/A")) {
                        data.setTemperature(Double.parseDouble(tempStr));
                    }

                    batch.add(data);
                    if (batch.size() >= 1000) {
                        repository.saveAll(batch);
                        batch.clear();
                    }
                } catch (Exception e) {
                    
                }
            }
            if (!batch.isEmpty()) {
                repository.saveAll(batch);
            }
            System.out.println("Data successfully : " + repository.count());
        } catch (IOException e) {
            System.err.println("Failed CSV file: " + e.getMessage());
        }
    }
}
