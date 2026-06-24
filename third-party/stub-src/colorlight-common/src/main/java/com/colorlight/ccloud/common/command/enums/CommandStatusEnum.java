package com.colorlight.ccloud.common.command.enums;

public enum CommandStatusEnum {
    SENDING("SENDING", "sending"),
    SUCCESS("SUCCESS", "success"),
    FAILED("FAILED", "failed");

    private final String code;
    private final String description;

    CommandStatusEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public static CommandStatusEnum fromCode(String code) {
        for (CommandStatusEnum value : values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return null;
    }

    public boolean isSuccess() {
        return this == SUCCESS;
    }

    public boolean isFailed() {
        return this == FAILED;
    }

    public String getValue() {
        return code;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}

