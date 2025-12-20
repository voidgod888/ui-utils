package com.ui_utils;

import com.google.gson.Gson;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import com.ui_utils.gui.UpdateScreen;

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Level;

import static com.ui_utils.MainClient.getModVersion;

public class UpdateUtils {

    public static volatile boolean isOutdated;
    public static volatile String version;
    public static volatile String mcVersion;
    public static boolean messageShown;
    public static final String currentVersion = getModVersion("ui-utils");

    public static void checkForUpdates() {
        CompletableFuture.runAsync(() -> {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.github.com/repos/Coderx-Gamer/ui-utils/releases/latest"))
                    .header("Accept", "application/vnd.github.v3+json")
                    .build();

            try {
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                if (response.statusCode() == 200) {
                    Gson gson = new Gson();
                    GithubRelease release = gson.fromJson(response.body(), GithubRelease.class);

                    String latestVersion = release.getTagName();
                    String latestMcVersion = release.getMcVersion();

                    MainClient.LOGGER.info("Latest version: " + latestVersion + " Current version: " + currentVersion);

                    version = latestVersion;
                    mcVersion = latestMcVersion;

                    if (latestVersion != null && !latestVersion.equals(currentVersion)) {
                        isOutdated = true;
                    }

                } else {
                    MainClient.LOGGER.error("Failed to fetch the latest version. Status code: " + response.statusCode());
                }
            } catch (Exception e) {
                MainClient.LOGGER.error("Failed to check for updates: " + e);
            }
        });
    }

    public static void downloadUpdate() {
        MainClient.LOGGER.info("Opening download link...");
        try {
            String url = "https://ui-utils.com?ref=ingame&cv=" + currentVersion;
            URI uri = new URI(url);
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(uri);
            } else {
                // Use ProcessBuilder instead of Runtime.exec
                new ProcessBuilder("xdg-open", url).start();
            }
        } catch (IOException | URISyntaxException e) {
            MainClient.LOGGER.error("Failed to open update link: " + e.getLocalizedMessage());
        }
        MinecraftClient.getInstance().setScreen(new UpdateScreen(Text.empty()));
    }
}
