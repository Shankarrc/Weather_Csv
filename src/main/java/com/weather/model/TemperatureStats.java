package com.weather.model;

public class TemperatureStats {
    private Integer year;
    private Integer month;
    private Double high;
    private Double low;
    private Double median;

    public TemperatureStats(Integer year, Integer month, Double high, Double low, Double median) {
        this.year = year;
        this.month = month;
        this.high = high;
        this.low = low;
        this.median = median;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }

    public Double getHigh() {
        return high;
    }

    public void setHigh(Double high) {
        this.high = high;
    }

    public Double getLow() {
        return low;
    }

    public void setLow(Double low) {
        this.low = low;
    }

    public Double getMedian() {
        return median;
    }

    public void setMedian(Double median) {
        this.median = median;
    }
}
