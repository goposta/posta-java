package com.github.goposta.posta;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MessagesTest {

    private static final String MESSAGE = "{\"success\":true,\"data\":{\"id\":1,\"uuid\":\"abc\"}}";

    @Test
    void setTeamPutsTeamIdAndSendsNullToClear() throws Exception {
        try (FakeServer server = new FakeServer("application/json", MESSAGE)) {
            server.client().messages.setTeam("abc", null);

            assertEquals("PUT", server.method);
            assertEquals("/api/v1/workspaces/current/messages/abc/team", server.path);
            assertEquals("{\"team_id\":null}", server.body);
        }
    }

    @Test
    void updateTagsPutsAddAndRemove() throws Exception {
        try (FakeServer server = new FakeServer("application/json", MESSAGE)) {
            server.client().messages.updateTags("abc", List.of("vip"), null);

            assertEquals("PUT", server.method);
            assertEquals("/api/v1/workspaces/current/messages/abc/tags", server.path);
            assertEquals("{\"add\":[\"vip\"],\"remove\":[]}", server.body);
        }
    }

    @Test
    void tagsReadsMessageTags() throws Exception {
        String tags = "{\"success\":true,\"data\":[{\"tag\":\"vip\",\"count\":3}]}";
        try (FakeServer server = new FakeServer("application/json", tags)) {
            List<TagCount> result = server.client().messages.tags();

            assertEquals("GET", server.method);
            assertEquals("/api/v1/workspaces/current/message-tags", server.path);
            assertEquals("vip", result.get(0).getTag());
            assertEquals(3, result.get(0).getCount());
        }
    }

    @Test
    void listSendsRoutingFilters() throws Exception {
        String page = "{\"success\":true,\"data\":[],\"pageable\":{}}";
        try (FakeServer server = new FakeServer("application/json", page)) {
            server.client().messages.list(0, 20, new MessageListOptions()
                    .state("new").tag("vip").priority("urgent").teamId(4L).mine(true));

            assertEquals("/api/v1/workspaces/current/messages", server.path);
            assertEquals("page=0&size=20&state=new&tag=vip&priority=urgent&team_id=4&mine=true",
                    server.rawQuery);
        }
    }
}
