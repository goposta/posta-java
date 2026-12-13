package com.github.goposta.posta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * SubmissionQuery filters a form's submissions for {@link Submissions}. Unset
 * fields are left out of the query.
 *
 * <p>Answer filters work on typed answers: {@link #answer} means equality
 * ({@code field.department=sales}), and {@link #answerAtLeast} /
 * {@link #answerAtMost} bound a number, scale, rating, date, or time question
 * ({@code field.nps[gte]=9}). A multi-choice question matches when the value is
 * among the chosen options. Filters are sent in the order they were added.</p>
 *
 * <pre>{@code
 * new SubmissionQuery().answer("department", "sales").answerAtLeast("nps", 9)
 * }</pre>
 */
public class SubmissionQuery {

    private Integer page;

    private Integer size;

    private String status;

    private String q;

    private String after;

    private String before;

    private String tag;

    private String priority;

    private final Map<String, Object> answers = new LinkedHashMap<>();

    /** Zero-based page number. */
    public SubmissionQuery page(Integer page) { this.page = page; return this; }
    public Integer getPage() { return page; }
    public SubmissionQuery size(Integer size) { this.size = size; return this; }
    public Integer getSize() { return size; }
    /** {@code received} and {@code flagged} by default: spam is not a response. */
    public SubmissionQuery status(String status) { this.status = status; return this; }
    public String getStatus() { return status; }
    /** Free-text search. */
    public SubmissionQuery q(String q) { this.q = q; return this; }
    public String getQ() { return q; }
    /** ISO-8601 lower bound on submission time. */
    public SubmissionQuery after(String after) { this.after = after; return this; }
    public String getAfter() { return after; }
    /** ISO-8601 upper bound on submission time. */
    public SubmissionQuery before(String before) { this.before = before; return this; }
    public String getBefore() { return before; }
    public SubmissionQuery tag(String tag) { this.tag = tag; return this; }
    public String getTag() { return tag; }
    /** {@code low}, {@code normal}, {@code high}, or {@code urgent}. */
    public SubmissionQuery priority(String priority) { this.priority = priority; return this; }
    public String getPriority() { return priority; }

    /** Keeps submissions whose answer to {@code key} equals {@code value}. */
    public SubmissionQuery answer(String key, Object value) {
        answers.put("field." + key, value);
        return this;
    }

    /** Keeps submissions whose answer to {@code key} is at least {@code value}. */
    public SubmissionQuery answerAtLeast(String key, Object value) {
        answers.put("field." + key + "[gte]", value);
        return this;
    }

    /** Keeps submissions whose answer to {@code key} is at most {@code value}. */
    public SubmissionQuery answerAtMost(String key, Object value) {
        answers.put("field." + key + "[lte]", value);
        return this;
    }

    /** Keeps submissions whose answer to {@code key} lies within both bounds, inclusive. */
    public SubmissionQuery answerBetween(String key, Object min, Object max) {
        return answerAtLeast(key, min).answerAtMost(key, max);
    }

    /** The answer filters as query parameter names and values, in insertion order. */
    public Map<String, Object> getAnswers() {
        return Collections.unmodifiableMap(answers);
    }

    /**
     * Builds the query string for {@code formId}: form_id, the plain filters,
     * {@code extra} pairs (such as {@code format}), then the answer filters.
     */
    static String toQuery(long formId, SubmissionQuery query, Object... extra) {
        SubmissionQuery o = query == null ? new SubmissionQuery() : query;
        List<Object> pairs = new ArrayList<>(Arrays.asList(
                "form_id", formId, "page", o.page, "size", o.size,
                "status", o.status, "q", o.q, "after", o.after,
                "before", o.before, "tag", o.tag, "priority", o.priority));
        pairs.addAll(Arrays.asList(extra));
        for (Map.Entry<String, Object> e : o.answers.entrySet()) {
            pairs.add(e.getKey());
            pairs.add(e.getValue());
        }
        return Http.query(pairs.toArray());
    }
}
