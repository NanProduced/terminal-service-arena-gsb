package com.colorlight.ccloud.log.interfaces;

import com.colorlight.ccloud.log.dto.DeviceLogFileSaveDTO;

public interface DeviceLogFileSaveRpcService {
    void saveDeviceLog(DeviceLogFileSaveDTO dto);
}

