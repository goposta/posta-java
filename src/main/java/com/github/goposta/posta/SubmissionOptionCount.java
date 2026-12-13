package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * SubmissionOptionCount is one option of a choice question and how many
 * responses chose it.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SubmissionOptionCount {

    private String value;

    private String label;

    private long count;

    public String getValue() { return value; }
    public String getLabel() { return label; }
    public long getCount() { return count; }
}
