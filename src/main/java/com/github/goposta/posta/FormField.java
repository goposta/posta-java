package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

/**
 * FormField is one entry of a form's schema: a question, or a "section" that
 * starts a new page. Keys are stable: once saved, a key can be archived but
 * not renamed.
 *
 * <p>Type is "text", "textarea", "email", "phone", "number", "url", "date",
 * "time", "select", "multiselect", "checkbox", "scale", "rating", "hidden", or
 * "section". Role maps an answer onto the message: "sender_email",
 * "sender_name", "sender_phone", "subject", or "body".</p>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FormField {

    private String key;

    private String label;

    private String type;

    private Boolean required;

    private String role;

    /**
     * Pii marks personal data: hidden in notification emails, never prefilled
     * from links, encrypted at rest when the deployment has an encryption key,
     * and left out of webhooks when the form redacts PII from them.
     */
    private Boolean pii;

    @JsonProperty("min_len")
    private Integer minLen;

    @JsonProperty("max_len")
    private Integer maxLen;

    private Double min;

    private Double max;

    private String pattern;

    private List<FormFieldOption> options;

    /**
     * Display is "radio" or "dropdown" for "select", and "checkboxes" or
     * "list" for "multiselect".
     */
    private String display;

    @JsonProperty("min_label")
    private String minLabel;

    @JsonProperty("max_label")
    private String maxLabel;

    private String placeholder;

    private String help;

    private Boolean archived;

    /**
     * Next, on a section, is where its page leads: a later section's key or
     * "submit".
     */
    private String next;

    public FormField key(String key) { this.key = key; return this; }
    public String getKey() { return key; }
    public FormField label(String label) { this.label = label; return this; }
    public String getLabel() { return label; }
    public FormField type(String type) { this.type = type; return this; }
    public String getType() { return type; }
    public FormField required(Boolean required) { this.required = required; return this; }
    public Boolean getRequired() { return required; }
    public FormField role(String role) { this.role = role; return this; }
    public String getRole() { return role; }
    public FormField pii(Boolean pii) { this.pii = pii; return this; }
    public Boolean getPii() { return pii; }
    public FormField minLen(Integer minLen) { this.minLen = minLen; return this; }
    public Integer getMinLen() { return minLen; }
    public FormField maxLen(Integer maxLen) { this.maxLen = maxLen; return this; }
    public Integer getMaxLen() { return maxLen; }
    public FormField min(Double min) { this.min = min; return this; }
    public Double getMin() { return min; }
    public FormField max(Double max) { this.max = max; return this; }
    public Double getMax() { return max; }
    public FormField pattern(String pattern) { this.pattern = pattern; return this; }
    public String getPattern() { return pattern; }
    public FormField options(List<FormFieldOption> options) { this.options = options; return this; }
    public List<FormFieldOption> getOptions() { return options; }
    public FormField display(String display) { this.display = display; return this; }
    public String getDisplay() { return display; }
    public FormField minLabel(String minLabel) { this.minLabel = minLabel; return this; }
    public String getMinLabel() { return minLabel; }
    public FormField maxLabel(String maxLabel) { this.maxLabel = maxLabel; return this; }
    public String getMaxLabel() { return maxLabel; }
    public FormField placeholder(String placeholder) { this.placeholder = placeholder; return this; }
    public String getPlaceholder() { return placeholder; }
    public FormField help(String help) { this.help = help; return this; }
    public String getHelp() { return help; }
    public FormField archived(Boolean archived) { this.archived = archived; return this; }
    public Boolean getArchived() { return archived; }
    public FormField next(String next) { this.next = next; return this; }
    public String getNext() { return next; }
}
