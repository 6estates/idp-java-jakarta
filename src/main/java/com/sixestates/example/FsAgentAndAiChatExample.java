package com.sixestates.example;

import com.sixestates.Idp;
import com.sixestates.type.OauthDTO;
import com.sixestates.utils.OauthUtils;

import java.nio.file.Files;
import java.nio.file.Path;

public class FsAgentAndAiChatExample {
    private static final Path FILE_PATH = Path.of("src/main/resources/files/CBKS.pdf");
    private static final String HITL_APPLICATION_ID = null;

    public static void main(String[] ignored) {
        // Set the two base URLs for your deployment before requesting OAuth authorization.
        String idpHost = null;   // Default: https://idp-sea.6estates.com
        String oauthHost = null; // Default: https://oauth-sea.6estates.com
        Idp.setHosts(idpHost, oauthHost);

        String clientId = ExampleCredentials.clientId(null);
        String clientSecret = ExampleCredentials.clientSecret(null);
        run(clientId, clientSecret, FILE_PATH, AIChatExample.DEFAULT_MODEL, HITL_APPLICATION_ID);
    }

    public static void run(String clientId, String clientSecret, Path file, String model, String hitlApplicationId) {
        if (!Files.isRegularFile(file) || !Files.isReadable(file)) {
            throw new IllegalArgumentException("Pass a readable FS Agent input file: " + file);
        }
        clientId = ExampleCredentials.clientId(clientId);
        clientSecret = ExampleCredentials.clientSecret(clientSecret);
        OauthDTO oauthDTO = OauthUtils.getIDPAuthorization(clientId, clientSecret);
        Idp.initAuthorization(oauthDTO.getData().getValue());

        ExampleRun run = new ExampleRun();
        AIChatExample.run(run, model);
//        FsAgentExample.run(run, file);
//        ExtHistoryExample.convertToHitl(run, hitlApplicationId);
        run.finish();
    }
}
