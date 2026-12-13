package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * MessageAssignee is the workspace member a message is assigned to.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class MessageAssignee {

    private long id;

    private String name;

    public long getId() { return id; }
    public String getName() { return name; }
}
