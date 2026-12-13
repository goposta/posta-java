package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * TagCount is a tag in use and how many recent messages carry it.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TagCount {

    private String tag;

    private long count;

    public String getTag() { return tag; }
    public long getCount() { return count; }
}
