package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * CreateWorkspaceRequest creates a workspace. SeedDefaults, when true, fills
 * the new workspace with a starter set of languages and templates.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateWorkspaceRequest {

    /**
     * Name is the identifier, like {@code acme}: lowercase letters, digits
     * and hyphens, unique on the platform. Set Name, DisplayName or both; the
     * missing one is derived from the other. Name cannot change later.
     */
    private String name;

    @JsonProperty("display_name")
    private String displayName;

    private String description;

    @JsonProperty("default_language")
    private String defaultLanguage;

    @JsonProperty("seed_defaults")
    private Boolean seedDefaults;

    public CreateWorkspaceRequest name(String name) { this.name = name; return this; }
    public String getName() { return name; }
    public CreateWorkspaceRequest displayName(String displayName) { this.displayName = displayName; return this; }
    public String getDisplayName() { return displayName; }
    public CreateWorkspaceRequest description(String description) { this.description = description; return this; }
    public String getDescription() { return description; }
    public CreateWorkspaceRequest defaultLanguage(String defaultLanguage) { this.defaultLanguage = defaultLanguage; return this; }
    public String getDefaultLanguage() { return defaultLanguage; }
    public CreateWorkspaceRequest seedDefaults(Boolean seedDefaults) { this.seedDefaults = seedDefaults; return this; }
    public Boolean getSeedDefaults() { return seedDefaults; }
}
