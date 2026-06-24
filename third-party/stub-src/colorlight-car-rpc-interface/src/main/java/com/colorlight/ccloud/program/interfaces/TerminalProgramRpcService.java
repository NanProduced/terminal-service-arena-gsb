package com.colorlight.ccloud.program.interfaces;

import com.colorlight.ccloud.program.vo.RpcTerminalProgramVO;

import java.util.List;

public interface TerminalProgramRpcService {
    List<RpcTerminalProgramVO> getTerminalPrograms(Long deviceId);
}

