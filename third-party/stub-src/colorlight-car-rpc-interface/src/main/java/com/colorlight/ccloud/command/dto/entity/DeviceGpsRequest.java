package com.colorlight.ccloud.command.dto.entity;

import java.io.Serializable;

public class DeviceGpsRequest implements Serializable {
    private Long deviceId;
    private Long reportTime;
    private Double longitude;
    private Double latitude;
    private Double accuracy;
    private Double altitude;
    private Double speed;
    private Double direct;
    private Integer satellites;

    public DeviceGpsRequest() {
    }

    public DeviceGpsRequest(Long deviceId, Long reportTime, Double longitude, Double latitude, Double accuracy,
            Double altitude, Double speed, Double direct, Integer satellites) {
        this.deviceId = deviceId;
        this.reportTime = reportTime;
        this.longitude = longitude;
        this.latitude = latitude;
        this.accuracy = accuracy;
        this.altitude = altitude;
        this.speed = speed;
        this.direct = direct;
        this.satellites = satellites;
    }

    public static DeviceGpsRequestBuilder builder() {
        return new DeviceGpsRequestBuilder();
    }

    public Long getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public Long getReportTime() {
        return reportTime;
    }

    public void setReportTime(Long reportTime) {
        this.reportTime = reportTime;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(Double accuracy) {
        this.accuracy = accuracy;
    }

    public Double getAltitude() {
        return altitude;
    }

    public void setAltitude(Double altitude) {
        this.altitude = altitude;
    }

    public Double getSpeed() {
        return speed;
    }

    public void setSpeed(Double speed) {
        this.speed = speed;
    }

    public Double getDirect() {
        return direct;
    }

    public void setDirect(Double direct) {
        this.direct = direct;
    }

    public Integer getSatellites() {
        return satellites;
    }

    public void setSatellites(Integer satellites) {
        this.satellites = satellites;
    }

    public static class DeviceGpsRequestBuilder {
        private final DeviceGpsRequest value = new DeviceGpsRequest();

        public DeviceGpsRequestBuilder deviceId(Long deviceId) {
            value.setDeviceId(deviceId);
            return this;
        }

        public DeviceGpsRequestBuilder reportTime(Long reportTime) {
            value.setReportTime(reportTime);
            return this;
        }

        public DeviceGpsRequestBuilder longitude(Double longitude) {
            value.setLongitude(longitude);
            return this;
        }

        public DeviceGpsRequestBuilder latitude(Double latitude) {
            value.setLatitude(latitude);
            return this;
        }

        public DeviceGpsRequestBuilder accuracy(Double accuracy) {
            value.setAccuracy(accuracy);
            return this;
        }

        public DeviceGpsRequestBuilder altitude(Double altitude) {
            value.setAltitude(altitude);
            return this;
        }

        public DeviceGpsRequestBuilder speed(Double speed) {
            value.setSpeed(speed);
            return this;
        }

        public DeviceGpsRequestBuilder direct(Double direct) {
            value.setDirect(direct);
            return this;
        }

        public DeviceGpsRequestBuilder satellites(Integer satellites) {
            value.setSatellites(satellites);
            return this;
        }

        public DeviceGpsRequest build() {
            return value;
        }
    }
}

