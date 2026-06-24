package com.colorlight.ccloud.command.dto.entity;

import com.colorlight.ccloud.command.dto.enums.ReportResult;

import java.io.Serializable;

public class DeviceReportResponse implements Serializable {
    private ReportResult result;
    private String message;
    private Long processTime;
    private Long deviceId;
    private String extendInfo;

    public DeviceReportResponse() {
    }

    public DeviceReportResponse(ReportResult result, String message, Long processTime, Long deviceId, String extendInfo) {
        this.result = result;
        this.message = message;
        this.processTime = processTime;
        this.deviceId = deviceId;
        this.extendInfo = extendInfo;
    }

    public static DeviceReportResponse success(Long deviceId) {
        return new DeviceReportResponse(ReportResult.SUCCESS, "success", null, deviceId, null);
    }

    public static DeviceReportResponse success(Long deviceId, String message) {
        return new DeviceReportResponse(ReportResult.SUCCESS, message, null, deviceId, null);
    }

    public static DeviceReportResponse failed(Long deviceId, String message) {
        return new DeviceReportResponse(ReportResult.FAILED, message, null, deviceId, null);
    }

    public static DeviceReportResponse invalidParam(String message) {
        return new DeviceReportResponse(ReportResult.FAILED, message, null, null, null);
    }

    public static DeviceReportResponseBuilder builder() {
        return new DeviceReportResponseBuilder();
    }

    public ReportResult getResult() {
        return result;
    }

    public void setResult(ReportResult result) {
        this.result = result;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getProcessTime() {
        return processTime;
    }

    public void setProcessTime(Long processTime) {
        this.processTime = processTime;
    }

    public Long getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public String getExtendInfo() {
        return extendInfo;
    }

    public void setExtendInfo(String extendInfo) {
        this.extendInfo = extendInfo;
    }

    public static class DeviceReportResponseBuilder {
        private final DeviceReportResponse value = new DeviceReportResponse();

        public DeviceReportResponseBuilder result(ReportResult result) {
            value.setResult(result);
            return this;
        }

        public DeviceReportResponseBuilder message(String message) {
            value.setMessage(message);
            return this;
        }

        public DeviceReportResponseBuilder processTime(Long processTime) {
            value.setProcessTime(processTime);
            return this;
        }

        public DeviceReportResponseBuilder deviceId(Long deviceId) {
            value.setDeviceId(deviceId);
            return this;
        }

        public DeviceReportResponseBuilder extendInfo(String extendInfo) {
            value.setExtendInfo(extendInfo);
            return this;
        }

        public DeviceReportResponse build() {
            return value;
        }
    }
}

