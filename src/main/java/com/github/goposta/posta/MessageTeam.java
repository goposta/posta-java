package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * MessageTeam is the team a message is routed to.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class MessageTeam {

    private long id;

    private String name;

    public long getId() { return id; }
    public String getName() { return name; }
}
