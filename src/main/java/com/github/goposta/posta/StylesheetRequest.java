package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * StylesheetRequest creates or replaces a stylesheet.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StylesheetRequest {

    /**
     * Name is the identifier, like {@code brand}: lowercase letters, digits
     * and hyphens. Set Name, DisplayName or both; the missing one is derived
     * from the other.
     */
    private String name;

    @JsonProperty("display_name")
    private String displayName;

    private String css;

    public StylesheetRequest name(String name) { this.name = name; return this; }
    public String getName() { return name; }
    public StylesheetRequest displayName(String displayName) { this.displayName = displayName; return this; }
    public String getDisplayName() { return displayName; }
    public StylesheetRequest css(String css) { this.css = css; return this; }
    public String getCss() { return css; }
}
