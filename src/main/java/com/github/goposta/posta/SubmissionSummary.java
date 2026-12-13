package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

/**
 * SubmissionSummary holds per-question figures for a form's responses.
 * Truncated reports that it covers only the newest responses.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SubmissionSummary {

    private long total;

    private boolean truncated;

    private List<SubmissionFieldSummary> fields;

    public long getTotal() { return total; }
    public boolean isTruncated() { return truncated; }
    public List<SubmissionFieldSummary> getFields() { return fields; }
}
