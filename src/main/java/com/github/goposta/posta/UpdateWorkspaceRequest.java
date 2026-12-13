package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * UpdateWorkspaceRequest renames or re-describes a workspace.
 * A workspace's Name cannot change; set DisplayName to rename it.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateWorkspaceRequest {

    @JsonProperty("display_name")
    private String displayName;

    private String description;

    @JsonProperty("default_language")
    private String defaultLanguage;

    public UpdateWorkspaceRequest displayName(String displayName) { this.displayName = displayName; return this; }
    public String getDisplayName() { return displayName; }
    public UpdateWorkspaceRequest description(String description) { this.description = description; return this; }
    public String getDescription() { return description; }
    public UpdateWorkspaceRequest defaultLanguage(String defaultLanguage) { this.defaultLanguage = defaultLanguage; return this; }
    public String getDefaultLanguage() { return defaultLanguage; }
}
