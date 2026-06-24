package com.colorlight.ccloud.command.interfaces;

import com.colorlight.ccloud.command.dto.entity.DeviceGpsRequest;
import com.colorlight.ccloud.command.dto.entity.DeviceReportResponse;

public interface DeviceReportRpcService {
    DeviceReportResponse reportDeviceHeartbeat(Long deviceId, Long reportTime, String clientIp, String reportSource);

    DeviceReportResponse reportDeviceLedStatus(Long deviceId, Long reportTime, String report);

    DeviceReportResponse reportDeviceGps(DeviceGpsRequest request);
}

