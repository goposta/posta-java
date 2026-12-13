package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * RoutingRuleRef names a routing rule that matched a message.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RoutingRuleRef {

    private String uuid;

    private String name;

    public String getUuid() { return uuid; }
    public String getName() { return name; }
}
