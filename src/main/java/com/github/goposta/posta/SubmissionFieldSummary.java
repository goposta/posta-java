package com.github.goposta.posta;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

/**
 * SubmissionFieldSummary is what a form's responses say about one question:
 * option counts for choice questions, mean/min/max for numeric ones, and
 * recent samples for text. SamplesHidden reports that text answers are not
 * quoted because they are personal data the caller may not read in bulk.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SubmissionFieldSummary {

    private String key;

    private String label;

    private String type;

    private boolean pii;

    private long answered;

    private List<SubmissionOptionCount> options;

    private Double mean;

    private Double min;

    private Double max;

    private List<String> samples;

    @JsonProperty("samples_hidden")
    private boolean samplesHidden;

    public String getKey() { return key; }
    public String getLabel() { return label; }
    public String getType() { return type; }
    public boolean isPii() { return pii; }
    public long getAnswered() { return answered; }
    public List<SubmissionOptionCount> getOptions() { return options; }
    public Double getMean() { return mean; }
    public Double getMin() { return min; }
    public Double getMax() { return max; }
    public List<String> getSamples() { return samples; }
    public boolean isSamplesHidden() { return samplesHidden; }
}
