package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

/**
 * CreateFormRequest creates a form endpoint. Only Name or DisplayName is
 * required; the anti-spam defaults are sensible and can be tuned afterwards
 * with [FormsService.Update].
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateFormRequest {

    /**
     * Name is the identifier, like {@code contact-form}: lowercase letters,
     * digits and hyphens. Set Name, DisplayName or both; the missing one is
     * derived from the other.
     */
    private String name;

    @JsonProperty("display_name")
    private String displayName;

    private String description;

    /**
     * Mode is "inbox" (the default) or "collect". A collect form defaults to
     * a daily digest.
     */
    private String mode;

    /** Fields are questions to validate submissions against and store as typed data. */
    private List<FormField> fields;

    /** UnknownFields is "keep" (the default), "drop", or "reject". */
    @JsonProperty("unknown_fields")
    private String unknownFields;

    @JsonProperty("redact_pii_in_webhooks")
    private Boolean redactPiiInWebhooks;

    /**
     * AllowedOrigins lists the site origins permitted to submit. Combined
     * with StrictOrigin it is the main defence against a copied endpoint.
     */
    @JsonProperty("allowed_origins")
    private List<String> allowedOrigins;

    @JsonProperty("strict_origin")
    private boolean strictOrigin;

    /**
     * RequireNonce demands a short-lived signed nonce with each submission,
     * obtained from [FormsService.Nonce].
     */
    @JsonProperty("require_nonce")
    private boolean requireNonce;

    /**
     * RedirectURL sends browser form posts back to a thank-you page.
     */
    @JsonProperty("redirect_url")
    private String redirectUrl;

    @JsonProperty("allow_attachments")
    private boolean allowAttachments;

    /**
     * NotifyEmails receive an alert for each submission; NotifyMode is
     * "immediate", "hourly", "daily", or "off".
     */
    @JsonProperty("notify_emails")
    private List<String> notifyEmails;

    @JsonProperty("notify_mode")
    private String notifyMode;

    @JsonProperty("reply_from")
    private String replyFrom;

    @JsonProperty("reply_from_name")
    private String replyFromName;

    public CreateFormRequest name(String name) { this.name = name; return this; }
    public String getName() { return name; }
    public CreateFormRequest displayName(String displayName) { this.displayName = displayName; return this; }
    public String getDisplayName() { return displayName; }
    public CreateFormRequest description(String description) { this.description = description; return this; }
    public String getDescription() { return description; }
    public CreateFormRequest mode(String mode) { this.mode = mode; return this; }
    public String getMode() { return mode; }
    public CreateFormRequest fields(List<FormField> fields) { this.fields = fields; return this; }
    public List<FormField> getFields() { return fields; }
    public CreateFormRequest unknownFields(String unknownFields) { this.unknownFields = unknownFields; return this; }
    public String getUnknownFields() { return unknownFields; }
    public CreateFormRequest redactPiiInWebhooks(Boolean redactPiiInWebhooks) { this.redactPiiInWebhooks = redactPiiInWebhooks; return this; }
    public Boolean getRedactPiiInWebhooks() { return redactPiiInWebhooks; }
    public CreateFormRequest allowedOrigins(List<String> allowedOrigins) { this.allowedOrigins = allowedOrigins; return this; }
    public List<String> getAllowedOrigins() { return allowedOrigins; }
    public CreateFormRequest strictOrigin(boolean strictOrigin) { this.strictOrigin = strictOrigin; return this; }
    public boolean isStrictOrigin() { return strictOrigin; }
    public CreateFormRequest requireNonce(boolean requireNonce) { this.requireNonce = requireNonce; return this; }
    public boolean isRequireNonce() { return requireNonce; }
    public CreateFormRequest redirectUrl(String redirectUrl) { this.redirectUrl = redirectUrl; return this; }
    public String getRedirectUrl() { return redirectUrl; }
    public CreateFormRequest allowAttachments(boolean allowAttachments) { this.allowAttachments = allowAttachments; return this; }
    public boolean isAllowAttachments() { return allowAttachments; }
    public CreateFormRequest notifyEmails(List<String> notifyEmails) { this.notifyEmails = notifyEmails; return this; }
    public List<String> getNotifyEmails() { return notifyEmails; }
    public CreateFormRequest notifyMode(String notifyMode) { this.notifyMode = notifyMode; return this; }
    public String getNotifyMode() { return notifyMode; }
    public CreateFormRequest replyFrom(String replyFrom) { this.replyFrom = replyFrom; return this; }
    public String getReplyFrom() { return replyFrom; }
    public CreateFormRequest replyFromName(String replyFromName) { this.replyFromName = replyFromName; return this; }
    public String getReplyFromName() { return replyFromName; }
}
