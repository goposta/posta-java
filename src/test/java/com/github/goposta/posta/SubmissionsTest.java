package com.github.goposta.posta;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SubmissionsTest {

    @Test
    void queryEncodesAnswerFiltersInOrderWithBracketsEscaped() {
        SubmissionQuery query = new SubmissionQuery()
                .page(1).size(20).status("received").tag("vip")
                .answer("department", "sales")
                .answerAtLeast("nps", 9)
                .answerAtMost("visited", "2026-01-31")
                .answer("subscribe", true);

        assertEquals("?form_id=7&page=1&size=20&status=received&tag=vip"
                        + "&field.department=sales"
                        + "&field.nps%5Bgte%5D=9"
                        + "&field.visited%5Blte%5D=2026-01-31"
                        + "&field.subscribe=true",
                SubmissionQuery.toQuery(7, query));
    }

    @Test
    void queryWithoutOptionsSendsOnlyFormId() {
        assertEquals("?form_id=7", SubmissionQuery.toQuery(7, null));
    }

    @Test
    void betweenSetsBothBounds() {
        assertEquals("?form_id=3&field.rating%5Bgte%5D=2&field.rating%5Blte%5D=4",
                SubmissionQuery.toQuery(3, new SubmissionQuery().answerBetween("rating", 2, 4)));
    }

    @Test
    void listHitsFormSubmissionsAndDecodesTypedData() throws Exception {
        String page = "{\"success\":true,\"data\":[{\"id\":1,\"uuid\":\"m1\",\"form_id\":7,"
                + "\"data\":{\"nps\":10,\"department\":\"sales\",\"topics\":[\"a\",\"b\"]},"
                + "\"schema_version\":2,\"tags\":[\"vip\"],\"priority\":\"high\","
                + "\"team_id\":4,\"team\":{\"id\":4,\"name\":\"Sales\"}}],"
                + "\"pageable\":{\"current_page\":0,\"size\":20,\"total_pages\":1,\"total_elements\":1}}";
        try (FakeServer server = new FakeServer("application/json", page)) {
            PageableResponse<Message> result = server.client().submissions.list(7,
                    new SubmissionQuery().answerAtLeast("nps", 9));

            assertEquals("GET", server.method);
            assertEquals("/api/v1/workspaces/current/form-submissions", server.path);
            assertEquals("form_id=7&field.nps%5Bgte%5D=9", server.rawQuery);

            Message m = result.getData().get(0);
            assertEquals(10, m.getData().get("nps"));
            assertEquals(List.of("a", "b"), m.getData().get("topics"));
            assertEquals(2, m.getSchemaVersion());
            assertEquals(List.of("vip"), m.getTags());
            assertEquals("high", m.getPriority());
            assertEquals(4L, m.getTeamId());
            assertEquals("Sales", m.getTeam().getName());
        }
    }

    @Test
    void exportDownloadsTheFileInTheRequestedFormat() throws Exception {
        try (FakeServer server = new FakeServer("text/csv", "Email,NPS\na@example.com,10\n")) {
            Http.Download file = server.client().submissions.export(7, "csv",
                    new SubmissionQuery().answer("department", "sales"));

            assertEquals("/api/v1/workspaces/current/form-submissions/export", server.path);
            assertEquals("form_id=7&format=csv&field.department=sales", server.rawQuery);
            assertTrue(file.getContentType().startsWith("text/csv"));
            assertArrayEquals("Email,NPS\na@example.com,10\n".getBytes(StandardCharsets.UTF_8),
                    file.getData());
        }
    }

    @Test
    void summaryDecodesPerQuestionFigures() throws Exception {
        String summary = "{\"success\":true,\"data\":{\"total\":12,\"truncated\":false,\"fields\":["
                + "{\"key\":\"nps\",\"label\":\"NPS\",\"type\":\"scale\",\"answered\":12,\"mean\":8.5,\"min\":3,\"max\":10},"
                + "{\"key\":\"department\",\"label\":\"Dept\",\"type\":\"select\",\"answered\":11,"
                + "\"options\":[{\"value\":\"sales\",\"label\":\"Sales\",\"count\":7}]},"
                + "{\"key\":\"email\",\"label\":\"Email\",\"type\":\"email\",\"pii\":true,\"answered\":12,\"samples_hidden\":true}]}}";
        try (FakeServer server = new FakeServer("application/json", summary)) {
            SubmissionSummary s = server.client().submissions.summary(7);

            assertEquals("/api/v1/workspaces/current/form-submissions/summary", server.path);
            assertEquals("form_id=7", server.rawQuery);
            assertEquals(12, s.getTotal());
            assertEquals(8.5, s.getFields().get(0).getMean());
            assertEquals(7, s.getFields().get(1).getOptions().get(0).getCount());
            assertTrue(s.getFields().get(2).isPii());
            assertTrue(s.getFields().get(2).isSamplesHidden());
        }
    }

    @Test
    void formFieldsSerializeWithSnakeCaseNames() throws Exception {
        try (FakeServer server = new FakeServer("application/json", "{\"success\":true,\"data\":{\"id\":1}}")) {
            server.client().forms.create(new CreateFormRequest()
                    .name("Survey").mode("collect").unknownFields("drop").redactPiiInWebhooks(true)
                    .fields(List.of(
                            new FormField().key("intro").label("Intro").type("section").next("submit"),
                            new FormField().key("dept").label("Dept").type("select").minLen(1)
                                    .options(List.of(new FormFieldOption().value("sales").gotoSection("intro"))))));

            Map<?, ?> body = new com.fasterxml.jackson.databind.ObjectMapper().readValue(server.body, Map.class);
            assertEquals("collect", body.get("mode"));
            assertEquals("drop", body.get("unknown_fields"));
            assertEquals(true, body.get("redact_pii_in_webhooks"));
            List<?> fields = (List<?>) body.get("fields");
            assertEquals(Map.of("key", "intro", "label", "Intro", "type", "section", "next", "submit"),
                    fields.get(0));
            Map<?, ?> dept = (Map<?, ?>) fields.get(1);
            assertEquals(1, dept.get("min_len"));
            assertEquals(List.of(Map.of("value", "sales", "goto", "intro")), dept.get("options"));
        }
    }
}
