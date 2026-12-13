package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Workspace is a tenant: the boundary that owns templates, domains, keys, and
 * every other resource in this API. Role is the caller's own role in it.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Workspace {

    private long id;

    /**
     * Name is the workspace's identifier, like {@code acme}: lowercase
     * letters, digits and hyphens. It cannot change; DisplayName is the label.
     */
    private String name;

    @JsonProperty("display_name")
    private String displayName;

    private String description;

    @JsonProperty("owner_id")
    private long ownerId;

    private String role;

    @JsonProperty("is_personal")
    private boolean isPersonal;

    /**
     * System marks the workspace Posta itself sends from, such as
     * verification and password-reset mail.
     */
    private boolean system;

    @JsonProperty("created_at")
    private String createdAt;

    public long getId() { return id; }
    public String getName() { return name; }
    public String getDisplayName() { return displayName; }
    public String getDescription() { return description; }
    public long getOwnerId() { return ownerId; }
    public String getRole() { return role; }
    public boolean isIsPersonal() { return isPersonal; }
    public boolean isSystem() { return system; }
    public String getCreatedAt() { return createdAt; }
}
