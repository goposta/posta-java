package com.github.goposta.posta;

/**
 * MessageListOptions filters {@link Messages#list(int, int, MessageListOptions)}.
 * Unset fields are left out of the query.
 */
public class MessageListOptions {

    private Long formId;

    private String status;

    private String state;

    private String q;

    private String after;

    private String before;

    private String tag;

    private String priority;

    private Long teamId;

    private Boolean mine;

    /** Restricts the result to one form. */
    public MessageListOptions formId(Long formId) { this.formId = formId; return this; }
    public Long getFormId() { return formId; }
    /** Spam verdict: {@code received}, {@code flagged}, {@code spam}, {@code rejected}. */
    public MessageListOptions status(String status) { this.status = status; return this; }
    public String getStatus() { return status; }
    /** Triage state: {@code new}, {@code open}, {@code replied}, {@code closed}, {@code spam}. */
    public MessageListOptions state(String state) { this.state = state; return this; }
    public String getState() { return state; }
    /** Free-text search over sender, subject, and body. */
    public MessageListOptions q(String q) { this.q = q; return this; }
    public String getQ() { return q; }
    /** ISO-8601 lower bound on submission time. */
    public MessageListOptions after(String after) { this.after = after; return this; }
    public String getAfter() { return after; }
    /** ISO-8601 upper bound on submission time. */
    public MessageListOptions before(String before) { this.before = before; return this; }
    public String getBefore() { return before; }
    /** Keeps messages carrying this tag. */
    public MessageListOptions tag(String tag) { this.tag = tag; return this; }
    public String getTag() { return tag; }
    /** {@code low}, {@code normal}, {@code high}, or {@code urgent}. */
    public MessageListOptions priority(String priority) { this.priority = priority; return this; }
    public String getPriority() { return priority; }
    /** Keeps messages routed to this team. */
    public MessageListOptions teamId(Long teamId) { this.teamId = teamId; return this; }
    public Long getTeamId() { return teamId; }
    /** Keeps messages assigned to the caller or routed to one of their teams. */
    public MessageListOptions mine(Boolean mine) { this.mine = mine; return this; }
    public Boolean getMine() { return mine; }
}
