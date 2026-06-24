package com.colorlight.ccloud.command.dto;

import com.colorlight.ccloud.common.command.enums.CommandStatusEnum;

import java.io.Serializable;
import java.time.LocalDateTime;

public class CommandFinishDto implements Serializable {
    private String commandId;
    private Long deviceId;
    private CommandStatusEnum status;
    private String errorCode;
    private String errorMessage;
    private String responseData;
    private Integer durationMs;
    private LocalDateTime executeTime;
    private LocalDateTime completeTime;
    private String actionMessage;
    private Integer retryCount;

    public CommandFinishDto() {
    }

    public CommandFinishDto(String commandId, Long deviceId, CommandStatusEnum status, String errorCode,
            String errorMessage, String responseData, Integer durationMs, LocalDateTime executeTime,
            LocalDateTime completeTime, String actionMessage, Integer retryCount) {
        this.commandId = commandId;
        this.deviceId = deviceId;
        this.status = status;
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.responseData = responseData;
        this.durationMs = durationMs;
        this.executeTime = executeTime;
        this.completeTime = completeTime;
        this.actionMessage = actionMessage;
        this.retryCount = retryCount;
    }

    public static CommandFinishDtoBuilder builder() {
        return new CommandFinishDtoBuilder();
    }

    public String getCommandId() {
        return commandId;
    }

    public void setCommandId(String commandId) {
        this.commandId = commandId;
    }

    public Long getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public CommandStatusEnum getStatus() {
        return status;
    }

    public void setStatus(CommandStatusEnum status) {
        this.status = status;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getResponseData() {
        return responseData;
    }

    public void setResponseData(String responseData) {
        this.responseData = responseData;
    }

    public Integer getDurationMs() {
        return durationMs;
    }

    public void setDurationMs(Integer durationMs) {
        this.durationMs = durationMs;
    }

    public LocalDateTime getExecuteTime() {
        return executeTime;
    }

    public void setExecuteTime(LocalDateTime executeTime) {
        this.executeTime = executeTime;
    }

    public LocalDateTime getCompleteTime() {
        return completeTime;
    }

    public void setCompleteTime(LocalDateTime completeTime) {
        this.completeTime = completeTime;
    }

    public String getActionMessage() {
        return actionMessage;
    }

    public void setActionMessage(String actionMessage) {
        this.actionMessage = actionMessage;
    }

    public Integer getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
    }

    public static class CommandFinishDtoBuilder {
        private final CommandFinishDto value = new CommandFinishDto();

        public CommandFinishDtoBuilder commandId(String commandId) {
            value.setCommandId(commandId);
            return this;
        }

        public CommandFinishDtoBuilder deviceId(Long deviceId) {
            value.setDeviceId(deviceId);
            return this;
        }

        public CommandFinishDtoBuilder status(CommandStatusEnum status) {
            value.setStatus(status);
            return this;
        }

        public CommandFinishDtoBuilder errorCode(String errorCode) {
            value.setErrorCode(errorCode);
            return this;
        }

        public CommandFinishDtoBuilder errorMessage(String errorMessage) {
            value.setErrorMessage(errorMessage);
            return this;
        }

        public CommandFinishDtoBuilder responseData(String responseData) {
            value.setResponseData(responseData);
            return this;
        }

        public CommandFinishDtoBuilder durationMs(Integer durationMs) {
            value.setDurationMs(durationMs);
            return this;
        }

        public CommandFinishDtoBuilder executeTime(LocalDateTime executeTime) {
            value.setExecuteTime(executeTime);
            return this;
        }

        public CommandFinishDtoBuilder completeTime(LocalDateTime completeTime) {
            value.setCompleteTime(completeTime);
            return this;
        }

        public CommandFinishDtoBuilder actionMessage(String actionMessage) {
            value.setActionMessage(actionMessage);
            return this;
        }

        public CommandFinishDtoBuilder retryCount(Integer retryCount) {
            value.setRetryCount(retryCount);
            return this;
        }

        public CommandFinishDto build() {
            return value;
        }
    }
}

