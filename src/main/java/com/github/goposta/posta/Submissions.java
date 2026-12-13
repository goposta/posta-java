package com.github.goposta.posta;

import java.io.IOException;

/**
 * Reads a form's responses with their typed answers: pages of submissions,
 * per-question figures, and CSV or JSON exports. Reading needs only the
 * {@code read} scope; personal-data answers are exported only to keys with the
 * {@code admin} scope.
 */
public class Submissions {

    private final Http http;

    Submissions(Http http) {
        this.http = http;
    }

    /** Returns the first page of a form's submissions, newest first. */
    public PageableResponse<Message> list(long formId) throws PostaException, IOException {
        return list(formId, null);
    }

    /** Returns a page of a form's submissions, newest first, with their data. */
    public PageableResponse<Message> list(long formId, SubmissionQuery query)
            throws PostaException, IOException {
        return http.getPage(Http.WS + "/form-submissions"
                + SubmissionQuery.toQuery(formId, query), Message.class);
    }

    /** Summarizes all of a form's responses. */
    public SubmissionSummary summary(long formId) throws PostaException, IOException {
        return summary(formId, null);
    }

    /** Returns per-question counts, averages, and recent text answers. */
    public SubmissionSummary summary(long formId, SubmissionQuery query)
            throws PostaException, IOException {
        return http.get(Http.WS + "/form-submissions/summary"
                + SubmissionQuery.toQuery(formId, query), SubmissionSummary.class);
    }

    /** Downloads all of a form's submissions as {@code csv} or {@code json}. */
    public Http.Download export(long formId, String format) throws PostaException, IOException {
        return export(formId, format, null);
    }

    /**
     * Downloads the matching submissions as a file.
     *
     * @param format {@code csv} (labels as headers, the default when null) or {@code json}
     */
    public Http.Download export(long formId, String format, SubmissionQuery query)
            throws PostaException, IOException {
        return http.download(Http.WS + "/form-submissions/export"
                + SubmissionQuery.toQuery(formId, query, "format", format == null ? "csv" : format));
    }
}
