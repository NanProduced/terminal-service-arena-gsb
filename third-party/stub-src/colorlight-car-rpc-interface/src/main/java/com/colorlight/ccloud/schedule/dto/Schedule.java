package com.colorlight.ccloud.schedule.dto;

import java.io.Serializable;
import java.util.List;

public class Schedule implements Serializable {
    private List<ContentsSchedule> contentsSchedule;
    private List<CommandSchedule> commandSchedule;
    private List<FenceDTO> fences;

    public Schedule() {
    }

    public Schedule(List<ContentsSchedule> contentsSchedule, List<CommandSchedule> commandSchedule) {
        this.contentsSchedule = contentsSchedule;
        this.commandSchedule = commandSchedule;
    }

    public Schedule(List<ContentsSchedule> contentsSchedule, List<CommandSchedule> commandSchedule, List<FenceDTO> fences) {
        this.contentsSchedule = contentsSchedule;
        this.commandSchedule = commandSchedule;
        this.fences = fences;
    }

    public static boolean isEmpty(Schedule schedule) {
        return schedule == null;
    }

    public static ScheduleBuilder builder() {
        return new ScheduleBuilder();
    }

    public List<ContentsSchedule> getContentsSchedule() {
        return contentsSchedule;
    }

    public void setContentsSchedule(List<ContentsSchedule> contentsSchedule) {
        this.contentsSchedule = contentsSchedule;
    }

    public List<CommandSchedule> getCommandSchedule() {
        return commandSchedule;
    }

    public void setCommandSchedule(List<CommandSchedule> commandSchedule) {
        this.commandSchedule = commandSchedule;
    }

    public List<FenceDTO> getFences() {
        return fences;
    }

    public void setFences(List<FenceDTO> fences) {
        this.fences = fences;
    }

    public static class ContentsSchedule implements Serializable {
    }

    public static class CommandSchedule implements Serializable {
    }

    public static class Content implements Serializable {
    }

    public static class CommandOperation implements Serializable {
    }

    public static class ContentsOperation implements Serializable {
    }

    public static class LimitDate implements Serializable {
    }

    public static class LimitTime implements Serializable {
    }

    public static class ScheduleBuilder {
        private final Schedule value = new Schedule();

        public ScheduleBuilder contentsSchedule(List<ContentsSchedule> contentsSchedule) {
            value.setContentsSchedule(contentsSchedule);
            return this;
        }

        public ScheduleBuilder commandSchedule(List<CommandSchedule> commandSchedule) {
            value.setCommandSchedule(commandSchedule);
            return this;
        }

        public ScheduleBuilder fences(List<FenceDTO> fences) {
            value.setFences(fences);
            return this;
        }

        public Schedule build() {
            return value;
        }
    }
}

