package com.szorter.link;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class LinkPair {
    @Id
    private String id;
    private String originalUrl;

    public LinkPair(String id, String originalUrl) {
        this.id = id;
        this.originalUrl = originalUrl;
    }

    public LinkPair(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public LinkPair() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }
}
