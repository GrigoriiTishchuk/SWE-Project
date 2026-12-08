package com.edujournal.view.common;

import com.edujournal.Main;
import com.edujournal.backend.utils.UserSession;
import com.edujournal.config.LocalizationManager;
import com.edujournal.dao.LocalizationDAO;
import com.edujournal.dao.UserDAO;
import com.edujournal.entity.Role;
import com.edujournal.model.UserDTO;
import com.edujournal.view.LoginPage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.util.Locale;
import java.util.function.Consumer;

/**
 * Builds the shared page header with year, language, account, and logout controls.
 */
public class TopBar {
    private static final String RUSSIAN = "Русский";
    private static final String TURKISH = "Türkçe";
    private static final String ARABIC = "العربية";

    private TopBar() {
    }

    private static String localeToLanguage(Locale locale) {
        return switch (locale.getLanguage()) {
            case "ru" -> RUSSIAN;
            case "tr" -> TURKISH;
            case "ar" -> ARABIC;
            default   -> "English";
        };
    }

    /**
     * Creates a header without a callback for year changes.
     *
     * @param title page title
     * @param role current user's role
     * @param showYear whether the academic-year selector is visible
     * @return the configured header
     */
    public static HBox build(String title, Role role, boolean showYear) {
        return build(title, role, showYear, null);
    }

    /**
     * Creates a header and optionally notifies a caller when the academic year changes.
     *
     * @param title page title
     * @param role current user's role
     * @param showYear whether the academic-year selector is visible
     * @param onYearChange callback receiving the newly selected year, or {@code null}
     * @return the configured header
     */
    public static HBox build(String title, Role role, boolean showYear, Consumer<String> onYearChange) {
        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #111827;");

        HBox spacer = new HBox();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        ComboBox<String> studyingYear = new ComboBox<>();
        studyingYear.getItems().addAll("2026/2027", "2025/2026", "2024/2025");
        studyingYear.setValue("2026/2027");
        studyingYear.setVisible(showYear);
        studyingYear.getStyleClass().addAll("combo-btn", "combo-btn-primary");
        if (onYearChange != null) {
            studyingYear.valueProperty().addListener((obs, old, val) -> {
                if (val != null) {
                    onYearChange.accept(val);
                }
            });
        }

        ComboBox<String> languageSelector = new ComboBox<>();
        languageSelector.getItems().addAll("English", TURKISH, RUSSIAN, ARABIC);
        languageSelector.setValue(localeToLanguage(LocalizationManager.getCurrentLocale()));
        languageSelector.getStyleClass().addAll("combo-btn", "combo-btn-primary");
        languageSelector.valueProperty().addListener((obs, old, val) -> {
            if (val == null) {
                return;
            }
            Locale locale = switch (val) {
                case RUSSIAN -> new Locale("ru", "RU");
                case TURKISH -> new Locale("tr", "TR");
                case ARABIC  -> new Locale("ar", "SA");
                default        -> new Locale("en", "US");
            };
            LocalizationManager.setLocale(locale);
            UserDTO currentUser = UserSession.getInstance().getCurrentUser();
            if (currentUser != null) {
                new UserDAO().updateLocale(currentUser.getId(), locale.toString());
            }
            Main.reloadPage();
        });

        Circle avatar = new Circle(20, Color.web("#9CA3AF"));

        UserDTO currentUser = UserSession.getInstance().getCurrentUser();
        String fullName = currentUser != null
                ? currentUser.getFirstName() + " " + currentUser.getLastName()
                : "Unknown";
        Label name = new Label(fullName);
        name.setStyle("-fx-font-weight: bold; -fx-text-fill: #111827;");
        String roleLang = LocalizationManager.getCurrentLocale().toString();
        Label roleLabel = new Label(new LocalizationDAO().getRoleLabel(role.name(), roleLang));
        roleLabel.setStyle("-fx-text-fill: #6B7280; -fx-font-size: 11px;");

        VBox userInfo = new VBox(2, name, roleLabel);
        userInfo.setAlignment(Pos.CENTER_LEFT);
        HBox userBox = new HBox(10, avatar, userInfo);
        userBox.setAlignment(Pos.CENTER);

        Button exitBtn = new Button("⏻");
        exitBtn.setStyle("-fx-background-color: transparent; -fx-font-size: 30px; -fx-text-fill: #6B7280; -fx-cursor: hand;");
        exitBtn.setOnMouseEntered(e -> exitBtn.setStyle("-fx-background-color: transparent; -fx-font-size: 30px; -fx-text-fill: #EF4444; -fx-cursor: hand;"));
        exitBtn.setOnMouseExited(e -> exitBtn.setStyle("-fx-background-color: transparent; -fx-font-size: 30px; -fx-text-fill: #6B7280; -fx-cursor: hand;"));
        exitBtn.setOnAction(e -> {
            LocalizationManager.setLocale(new Locale("en", "US"));
            UserSession.getInstance().cleanUserSession();
            Main.showPage(new LoginPage());
        });

        HBox rightBox = new HBox(16, studyingYear, languageSelector, userBox, exitBtn);
        rightBox.setAlignment(Pos.CENTER);

        HBox topBar = new HBox(16, titleLabel, spacer, rightBox);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(0, 0, 8, 0));
        topBar.getStylesheets().add(TopBar.class.getResource("/css/button.css").toExternalForm());
        return topBar;
    }
}
