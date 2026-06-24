package com.colorlight.ccloud.attachment.interfaces;

import java.util.Map;

public interface AttachmentRpcService {
    Map<Integer, String> getAttachmentId(String mediaMd5);
}

