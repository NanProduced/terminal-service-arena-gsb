package com.colorlight.ccloud.program.vo;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

public class RpcTerminalProgramVO implements Serializable {
    private int id;
    private LocalDateTime date;
    private LocalDateTime dateGmt;
    private LocalDateTime modified;
    private LocalDateTime modifiedGmt;
    private String type;
    private Title title;
    private Links links;

    public RpcTerminalProgramVO() {
    }

    public RpcTerminalProgramVO(int id, LocalDateTime date, LocalDateTime dateGmt, LocalDateTime modified,
            LocalDateTime modifiedGmt, String type, Title title, Links links) {
        this.id = id;
        this.date = date;
        this.dateGmt = dateGmt;
        this.modified = modified;
        this.modifiedGmt = modifiedGmt;
        this.type = type;
        this.title = title;
        this.links = links;
    }

    public static RpcTerminalProgramVOBuilder builder() {
        return new RpcTerminalProgramVOBuilder();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public LocalDateTime getDateGmt() {
        return dateGmt;
    }

    public void setDateGmt(LocalDateTime dateGmt) {
        this.dateGmt = dateGmt;
    }

    public LocalDateTime getModified() {
        return modified;
    }

    public void setModified(LocalDateTime modified) {
        this.modified = modified;
    }

    public LocalDateTime getModifiedGmt() {
        return modifiedGmt;
    }

    public void setModifiedGmt(LocalDateTime modifiedGmt) {
        this.modifiedGmt = modifiedGmt;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Title getTitle() {
        return title;
    }

    public void setTitle(Title title) {
        this.title = title;
    }

    public Links getLinks() {
        return links;
    }

    public void setLinks(Links links) {
        this.links = links;
    }

    public static class Title implements Serializable {
        private String rendered;

        public Title() {
        }

        public Title(String rendered) {
            this.rendered = rendered;
        }

        public String getRendered() {
            return rendered;
        }

        public void setRendered(String rendered) {
            this.rendered = rendered;
        }
    }

    public static class Links implements Serializable {
        private List<WpAttachment> wpAttachment;

        public List<WpAttachment> getWpAttachment() {
            return wpAttachment;
        }

        public void setWpAttachment(List<WpAttachment> wpAttachment) {
            this.wpAttachment = wpAttachment;
        }
    }

    public static class WpAttachment implements Serializable {
        private String href;

        public WpAttachment() {
        }

        public WpAttachment(String href) {
            this.href = href;
        }

        public String getHref() {
            return href;
        }

        public void setHref(String href) {
            this.href = href;
        }
    }

    public static class RpcTerminalProgramVOBuilder {
        private final RpcTerminalProgramVO value = new RpcTerminalProgramVO();

        public RpcTerminalProgramVOBuilder id(int id) {
            value.setId(id);
            return this;
        }

        public RpcTerminalProgramVOBuilder date(LocalDateTime date) {
            value.setDate(date);
            return this;
        }

        public RpcTerminalProgramVOBuilder dateGmt(LocalDateTime dateGmt) {
            value.setDateGmt(dateGmt);
            return this;
        }

        public RpcTerminalProgramVOBuilder modified(LocalDateTime modified) {
            value.setModified(modified);
            return this;
        }

        public RpcTerminalProgramVOBuilder modifiedGmt(LocalDateTime modifiedGmt) {
            value.setModifiedGmt(modifiedGmt);
            return this;
        }

        public RpcTerminalProgramVOBuilder type(String type) {
            value.setType(type);
            return this;
        }

        public RpcTerminalProgramVOBuilder title(Title title) {
            value.setTitle(title);
            return this;
        }

        public RpcTerminalProgramVOBuilder links(Links links) {
            value.setLinks(links);
            return this;
        }

        public RpcTerminalProgramVO build() {
            return value;
        }
    }
}

