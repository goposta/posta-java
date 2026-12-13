package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * ImportHTMLRequest creates a template from a raw HTML document, letting Posta
 * derive the text alternative. Only Html is required; every other field
 * overrides a default. {@link Templates#importHtml(ImportHTMLRequest)} sends it
 * as {@code multipart/form-data}, with Html as the {@code file} part.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ImportHTMLRequest {

    /**
     * Name is the template's identifier, like {@code welcome-email}. Derived
     * from DisplayName, or from the uploaded file's name, when unset.
     */
    private String name;

    /** DisplayName is the template's label. Defaults to Name. */
    @JsonProperty("display_name")
    private String displayName;

    /** Description defaults to "Imported from &lt;filename&gt;". */
    private String description;

    /**
     * SubjectTemplate is sent as the {@code subject} field. Defaults to the
     * document's {@code <title>}.
     */
    @JsonProperty("subject_template")
    private String subjectTemplate;

    /** Html is the document to import, at most 2 MB. Required. */
    private String html;

    /** Language defaults to the workspace's default language. */
    private String language;

    public ImportHTMLRequest name(String name) { this.name = name; return this; }
    public String getName() { return name; }
    public ImportHTMLRequest displayName(String displayName) { this.displayName = displayName; return this; }
    public String getDisplayName() { return displayName; }
    public ImportHTMLRequest description(String description) { this.description = description; return this; }
    public String getDescription() { return description; }
    public ImportHTMLRequest subjectTemplate(String subjectTemplate) { this.subjectTemplate = subjectTemplate; return this; }
    public String getSubjectTemplate() { return subjectTemplate; }
    public ImportHTMLRequest html(String html) { this.html = html; return this; }
    public String getHtml() { return html; }
    public ImportHTMLRequest language(String language) { this.language = language; return this; }
    public String getLanguage() { return language; }
}
