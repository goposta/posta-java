package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * FormFieldOption is one choice of a "select" or "multiselect" question.
 * Value is what is submitted, stored in a message's data, and matched by
 * routing rules. On a single-choice question, Goto names the section the
 * answer leads to, or "submit".
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FormFieldOption {

    private String value;

    private String label;

    @JsonProperty("goto")
    private String gotoSection;

    public FormFieldOption value(String value) { this.value = value; return this; }
    public String getValue() { return value; }
    public FormFieldOption label(String label) { this.label = label; return this; }
    public String getLabel() { return label; }
    public FormFieldOption gotoSection(String gotoSection) { this.gotoSection = gotoSection; return this; }
    public String getGotoSection() { return gotoSection; }
}
