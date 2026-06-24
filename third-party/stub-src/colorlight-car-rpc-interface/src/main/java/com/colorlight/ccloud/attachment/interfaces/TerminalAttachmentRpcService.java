package com.colorlight.ccloud.attachment.interfaces;

import com.colorlight.ccloud.attachment.vo.RpcTerminalAttachmentVO;

import java.util.List;

public interface TerminalAttachmentRpcService {
    List<RpcTerminalAttachmentVO> getTerminalAttachments(Integer programId);

    List<RpcTerminalAttachmentVO> getTerminalAttachments(Integer programId, Long deviceId);
}

