package com.colorlight.ccloud.attachment.vo;

import java.io.Serializable;

public class RpcTerminalAttachmentVO implements Serializable {
    private Long size;
    private String url;

    public RpcTerminalAttachmentVO() {
    }

    public RpcTerminalAttachmentVO(Long size, String url) {
        this.size = size;
        this.url = url;
    }

    public static RpcTerminalAttachmentVOBuilder builder() {
        return new RpcTerminalAttachmentVOBuilder();
    }

    public Long getSize() {
        return size;
    }

    public void setSize(Long size) {
        this.size = size;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public static class RpcTerminalAttachmentVOBuilder {
        private Long size;
        private String url;

        public RpcTerminalAttachmentVOBuilder size(Long size) {
            this.size = size;
            return this;
        }

        public RpcTerminalAttachmentVOBuilder url(String url) {
            this.url = url;
            return this;
        }

        public RpcTerminalAttachmentVO build() {
            return new RpcTerminalAttachmentVO(size, url);
        }
    }
}

