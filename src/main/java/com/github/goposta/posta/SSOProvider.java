package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * SSOProvider identifies the single sign-on provider an address should use.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SSOProvider {

    /**
     * Name is the provider's identifier, the one
     * {@link Auth#authorizeUrl(String)} takes. DisplayName is its label.
     */
    private String name;

    @JsonProperty("display_name")
    private String displayName;

    private String type;

    public String getName() { return name; }
    public String getDisplayName() { return displayName; }
    public String getType() { return type; }
}
