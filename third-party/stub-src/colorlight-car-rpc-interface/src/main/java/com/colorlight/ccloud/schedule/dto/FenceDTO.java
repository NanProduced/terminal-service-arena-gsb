package com.colorlight.ccloud.schedule.dto;

import com.colorlight.ccloud.schedule.region.RegionInfo;

import java.io.Serializable;

public class FenceDTO implements Serializable {
    private String fenceId;
    private RegionInfo regionInfo;

    public FenceDTO() {
    }

    public FenceDTO(String fenceId, RegionInfo regionInfo) {
        this.fenceId = fenceId;
        this.regionInfo = regionInfo;
    }

    public static FenceDTOBuilder builder() {
        return new FenceDTOBuilder();
    }

    public String getFenceId() {
        return fenceId;
    }

    public void setFenceId(String fenceId) {
        this.fenceId = fenceId;
    }

    public RegionInfo getRegionInfo() {
        return regionInfo;
    }

    public void setRegionInfo(RegionInfo regionInfo) {
        this.regionInfo = regionInfo;
    }

    public static class FenceDTOBuilder {
        private final FenceDTO value = new FenceDTO();

        public FenceDTOBuilder fenceId(String fenceId) {
            value.setFenceId(fenceId);
            return this;
        }

        public FenceDTOBuilder regionInfo(RegionInfo regionInfo) {
            value.setRegionInfo(regionInfo);
            return this;
        }

        public FenceDTO build() {
            return value;
        }
    }
}

