package com.github.goposta.posta;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** name is the identifier and display_name the label on every named resource. */
class NamingTest {

    private static final ObjectMapper JSON = new ObjectMapper();

    @Test
    void createWorkspaceSendsNameAndDisplayName() throws Exception {
        String ws = "{\"success\":true,\"data\":{\"id\":3,\"name\":\"acme\",\"display_name\":\"Acme Inc.\"}}";
        try (FakeServer server = new FakeServer("application/json", ws)) {
            Workspace created = server.client().workspaces.create(new CreateWorkspaceRequest()
                    .name("acme").displayName("Acme Inc."));

            assertEquals(Map.of("name", "acme", "display_name", "Acme Inc."),
                    JSON.readValue(server.body, Map.class));
            assertEquals("acme", created.getName());
            assertEquals("Acme Inc.", created.getDisplayName());
        }
    }

    @Test
    void updateWorkspaceSendsOnlyDisplayName() throws Exception {
        try (FakeServer server = new FakeServer("application/json", "{\"success\":true,\"data\":{\"id\":3}}")) {
            server.client().workspaces.update(new UpdateWorkspaceRequest().displayName("Acme Corp"));

            assertEquals("{\"display_name\":\"Acme Corp\"}", server.body);
        }
    }

    @Test
    void formTemplateAndStylesheetRequestsSendDisplayName() throws Exception {
        try (FakeServer server = new FakeServer("application/json", "{\"success\":true,\"data\":{\"id\":1}}")) {
            PostaClient client = server.client();

            client.forms.create(new CreateFormRequest().name("contact-form").displayName("Contact"));
            Map<?, ?> form = JSON.readValue(server.body, Map.class);
            assertEquals("contact-form", form.get("name"));
            assertEquals("Contact", form.get("display_name"));

            client.templates.create(new CreateTemplateRequest().name("welcome-email").displayName("Welcome"));
            assertEquals(Map.of("name", "welcome-email", "display_name", "Welcome"),
                    JSON.readValue(server.body, Map.class));

            client.stylesheets.create(new StylesheetRequest().displayName("Brand"));
            assertEquals("{\"display_name\":\"Brand\"}", server.body);
        }
    }

    @Test
    void responsesDecodeDisplayName() throws Exception {
        assertEquals("Contact", JSON.readValue(
                "{\"name\":\"contact-form\",\"display_name\":\"Contact\"}", Form.class).getDisplayName());
        assertEquals("Welcome", JSON.readValue(
                "{\"name\":\"welcome-email\",\"display_name\":\"Welcome\"}", TemplateListItem.class).getDisplayName());
        assertEquals("Google", JSON.readValue(
                "{\"id\":1,\"name\":\"google\",\"display_name\":\"Google\"}", OAuthProvider.class).getDisplayName());
        AdminWorkspace aw = JSON.readValue(
                "{\"id\":2,\"name\":\"acme\",\"display_name\":\"Acme\",\"plan_name\":\"Pro\"}", AdminWorkspace.class);
        assertEquals("acme", aw.getName());
        assertEquals("Acme", aw.getDisplayName());
    }

    @Test
    void discoverSsoDecodesNameAndDisplayName() throws Exception {
        String sso = "{\"success\":true,\"data\":{\"name\":\"okta\",\"display_name\":\"Okta\",\"type\":\"oidc\"}}";
        try (FakeServer server = new FakeServer("application/json", sso)) {
            SSOProvider p = server.client().auth.discoverSso("a@example.com");

            assertEquals("okta", p.getName());
            assertEquals("Okta", p.getDisplayName());
            assertEquals("oidc", p.getType());
        }
    }

    @Test
    void templateExportRoundTripsDisplayName() throws Exception {
        TemplateExport export = JSON.readValue(
                "{\"name\":\"welcome-email\",\"display_name\":\"Welcome\",\"versions\":[]}", TemplateExport.class);
        assertEquals("Welcome", export.getDisplayName());
        assertEquals("Welcome", JSON.readTree(JSON.writeValueAsString(export)).path("display_name").asText());
    }

    @Test
    void importHtmlUploadsMultipartWithFilePartAndOptionalFields() throws Exception {
        String tpl = "{\"success\":true,\"data\":{\"id\":9,\"name\":\"newsletter\",\"display_name\":\"Newsletter\"}}";
        try (FakeServer server = new FakeServer("application/json", tpl)) {
            Template t = server.client().templates.importHtml(new ImportHTMLRequest()
                    .name("newsletter").displayName("Newsletter").subjectTemplate("Hello {{.name}}")
                    .language("fr").description("From the CMS")
                    .html("<html><title>Hi</title><body>Hi</body></html>"));

            assertEquals("POST", server.method);
            assertEquals("/api/v1/workspaces/current/templates/import-html", server.path);
            assertTrue(server.body.startsWith("--posta"), "not a multipart body");
            assertTrue(server.body.trim().endsWith("--"), "multipart body not closed");
            assertTrue(server.body.contains(
                    "Content-Disposition: form-data; name=\"file\"; filename=\"newsletter.html\"\r\n"));
            assertTrue(server.body.contains("<html><title>Hi</title><body>Hi</body></html>"));
            assertField(server.body, "name", "newsletter");
            assertField(server.body, "display_name", "Newsletter");
            assertField(server.body, "subject", "Hello {{.name}}");
            assertField(server.body, "language", "fr");
            assertField(server.body, "description", "From the CMS");
            assertFalse(server.body.contains("subject_template"));
            assertEquals("Newsletter", t.getDisplayName());
        }
    }

    @Test
    void importHtmlSendsOnlyTheFileWhenNothingElseIsSet() throws Exception {
        try (FakeServer server = new FakeServer("application/json", "{\"success\":true,\"data\":{\"id\":9}}")) {
            server.client().templates.importHtml(new ImportHTMLRequest().html("<p>x</p>"));

            assertTrue(server.body.contains("name=\"file\"; filename=\"template.html\""));
            assertEquals(1, server.body.split("Content-Disposition").length - 1);
        }
    }

    private static void assertField(String body, String name, String value) {
        assertTrue(body.contains("Content-Disposition: form-data; name=\"" + name + "\"\r\n\r\n" + value + "\r\n"),
                "missing form field " + name);
    }
}
