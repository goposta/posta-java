package com.github.goposta.posta;

import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Reads and triages the submissions collected by web forms. */
public class Messages {

    private final Http http;

    Messages(Http http) {
        this.http = http;
    }

    /** Returns a page of messages. */
    public PageableResponse<Message> list(int page, int size) throws PostaException, IOException {
        return list(page, size, null, null, null, null);
    }

    /**
     * Returns a page of messages.
     *
     * @param formId restricts the result to one form, or null for all
     * @param status spam verdict: {@code received}, {@code flagged}, {@code spam}, {@code rejected}
     * @param state  triage state: {@code new}, {@code open}, {@code replied}, {@code closed}, {@code spam}
     * @param q      free-text search over sender, subject, and body
     */
    public PageableResponse<Message> list(int page, int size, Long formId,
                                          String status, String state, String q)
            throws PostaException, IOException {
        return list(page, size, new MessageListOptions()
                .formId(formId).status(status).state(state).q(q));
    }

    /** Returns a page of messages matching {@code options}, which may be null. */
    public PageableResponse<Message> list(int page, int size, MessageListOptions options)
            throws PostaException, IOException {
        MessageListOptions o = options == null ? new MessageListOptions() : options;
        return http.getPage(Http.WS + "/messages" + Http.query(
                "page", page, "size", size, "form_id", o.getFormId(),
                "status", o.getStatus(), "state", o.getState(), "q", o.getQ(),
                "after", o.getAfter(), "before", o.getBefore(), "tag", o.getTag(),
                "priority", o.getPriority(), "team_id", o.getTeamId(), "mine", o.getMine()),
                Message.class);
    }

    /**
     * Returns one message with its fields, attachments, and reply thread.
     * Reading a message marks it read.
     */
    public Message get(String uuid) throws PostaException, IOException {
        return http.get(Http.WS + "/messages/" + Http.seg(uuid), Message.class);
    }

    /** Removes a message. */
    public void delete(String uuid) throws PostaException, IOException {
        http.delete(Http.WS + "/messages/" + Http.seg(uuid));
    }

    /**
     * Returns total, unread, and spam message counts plus the number of forms in
     * the workspace.
     */
    public MessageStats stats() throws PostaException, IOException {
        return http.get(Http.WS + "/messages/stats", MessageStats.class);
    }

    /** Returns submission volume for the last {@code days} days (default 30). */
    public MessageAnalytics analytics(Integer days) throws PostaException, IOException {
        return http.get(Http.WS + "/messages/analytics" + Http.query("days", days),
                MessageAnalytics.class);
    }

    /** Answers a message's sender and records the reply on the thread. */
    public MessageReply reply(String uuid, ReplyMessageRequest request)
            throws PostaException, IOException {
        return http.post(Http.WS + "/messages/" + Http.seg(uuid) + "/reply", request,
                MessageReply.class);
    }

    /**
     * Moves a message through triage.
     *
     * @param state {@code new}, {@code open}, {@code replied}, {@code closed}, or {@code spam}
     * @param read  when non-null, also marks the message read or unread
     */
    public Message updateState(String uuid, String state, Boolean read)
            throws PostaException, IOException {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("state", state);
        if (read != null) {
            body.put("read", read);
        }
        return http.put(Http.WS + "/messages/" + Http.seg(uuid) + "/state", body, Message.class);
    }

    /**
     * Gives a message to a workspace member, or clears the assignment when
     * {@code userId} is null.
     */
    public Message assign(String uuid, Long userId) throws PostaException, IOException {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("user_id", userId);
        return http.put(Http.WS + "/messages/" + Http.seg(uuid) + "/assign", body, Message.class);
    }

    /**
     * Adds and removes tags. Tags are lowercased; a tag in both lists is
     * removed. Either list may be null.
     */
    public Message updateTags(String uuid, List<String> add, List<String> remove)
            throws PostaException, IOException {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("add", add == null ? List.of() : add);
        body.put("remove", remove == null ? List.of() : remove);
        return http.put(Http.WS + "/messages/" + Http.seg(uuid) + "/tags", body, Message.class);
    }

    /** Sets the priority: {@code low}, {@code normal}, {@code high}, or {@code urgent}. */
    public Message setPriority(String uuid, String priority) throws PostaException, IOException {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("priority", priority);
        return http.put(Http.WS + "/messages/" + Http.seg(uuid) + "/priority", body,
                Message.class);
    }

    /** Routes a message to a team, or clears its team when {@code teamId} is null. */
    public Message setTeam(String uuid, Long teamId) throws PostaException, IOException {
        // An ObjectNode keeps an explicit null, which the mapper's NON_NULL
        // inclusion would drop from a Map.
        ObjectNode body = http.mapper().createObjectNode().put("team_id", teamId);
        return http.put(Http.WS + "/messages/" + Http.seg(uuid) + "/team", body, Message.class);
    }

    /** Returns the tags on recent messages, most used first. */
    public List<TagCount> tags() throws PostaException, IOException {
        return http.getList(Http.WS + "/message-tags", TagCount.class);
    }

    /** Quarantines a message and optionally learns a filter from it. */
    public Message markSpam(String uuid, MarkSpamRequest request)
            throws PostaException, IOException {
        return http.post(Http.WS + "/messages/" + Http.seg(uuid) + "/spam",
                request == null ? new MarkSpamRequest() : request, Message.class);
    }

    /** Clears the spam verdict on a message. */
    public Message markNotSpam(String uuid) throws PostaException, IOException {
        return http.post(Http.WS + "/messages/" + Http.seg(uuid) + "/not-spam", null,
                Message.class);
    }

    /**
     * Downloads the file at {@code index} of a message. Indexes match the order
     * of the message's attachments.
     */
    public Http.Download downloadAttachment(String uuid, int index)
            throws PostaException, IOException {
        return http.download(Http.WS + "/messages/" + Http.seg(uuid)
                + "/attachments/" + Http.seg(index));
    }
}
