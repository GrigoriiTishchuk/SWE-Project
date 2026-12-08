package com.edujournal.view.teacher;

import com.edujournal.Main;
import com.edujournal.backend.service.AcademicGroupService;
import com.edujournal.backend.service.CourseService;
import com.edujournal.backend.utils.UserSession;
import com.edujournal.config.LocalizationManager;
import com.edujournal.entity.AcademicGroup;
import com.edujournal.entity.Role;
import com.edujournal.model.CourseDTO;
import com.edujournal.view.common.TopBar;
import com.edujournal.view.common.RoleBackground;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;

/**
 * Displays the teacher gradebook with course selection and grade, assessment, and notes tabs.
 */
public class TeacherGradebookPage extends BorderPane {

    private static final String ACTIVE_TAB_STYLE =
            "-fx-text-fill: #2563EB; -fx-font-size: 14px; -fx-cursor: hand;";
    private static final String INACTIVE_TAB_STYLE =
            "-fx-text-fill: #111827; -fx-font-size: 14px; -fx-cursor: hand;";
    private static final String ACTIVE_UNDERLINE =
            "-fx-background-color: #2563EB; -fx-min-height: 2; -fx-max-height: 2;";
    private static final String INACTIVE_UNDERLINE =
            "-fx-background-color: transparent; -fx-min-height: 2; -fx-max-height: 2;";

    private final String[] tabNames = {
        LocalizationManager.get("grades"),
        LocalizationManager.get("assessments"),
        LocalizationManager.get("notes")
    };
    private final Label[] tabLabels = new Label[tabNames.length];
    private final Region[] tabUnderlines = new Region[tabNames.length];
    private final StackPane contentArea = new StackPane();
    private final CourseService courseService = new CourseService();
    private int activeTab;

    private ComboBox<String> courseCombo;
    private ComboBox<String> groupCombo;
    private final String preSelectedCourse;

    /**
     * Creates the gradebook with the grades tab selected.
     */
    public TeacherGradebookPage() {
        this(0, null);
    }

    /**
     * Creates the gradebook with the specified tab selected.
     *
     * @param initialTab index of the initially selected tab
     */
    public TeacherGradebookPage(int initialTab) {
        this(initialTab, null);
    }

    /**
     * Creates the gradebook with a selected tab and optional preselected course.
     *
     * @param initialTab index of the initially selected tab
     * @param course course name to select initially, or {@code null} for no preselection
     */
    public TeacherGradebookPage(int initialTab, String course) {
        Main.setCurrentPageSupplier(TeacherGradebookPage::new);
        activeTab = initialTab;
        preSelectedCourse = course;
        setLeft(TeacherSidebar.build("Gradebook"));
        setCenter(RoleBackground.wrap(Role.TEACHER, buildContent()));
    }

    private VBox buildContent() {
        VBox content = new VBox(16);
        content.setPadding(new Insets(24));
        content.getStylesheets().add(TeacherGradebookPage.class.getResource("/css/table.css").toExternalForm());
        content.getStylesheets().add(TeacherGradebookPage.class.getResource("/css/button.css").toExternalForm());
        content.getChildren().addAll(
                TopBar.build(LocalizationManager.get("gradebook"), Role.TEACHER, false),
                buildFilterRow(),
                buildTabs(),
                contentArea
        );
        updateTabContent();
        return content;
    }

    private HBox buildFilterRow() {
        courseCombo = new ComboBox<>();
        courseCombo.setPromptText(LocalizationManager.get("chooseCourse"));
        courseCombo.setPrefWidth(220);
        courseCombo.getStyleClass().addAll("combo-btn", "combo-btn-primary");
        Integer userId = UserSession.getInstance().getCurrentUser().getId();
        for (CourseDTO c : courseService.findByUserId(userId))
            courseCombo.getItems().add(c.getName());

        groupCombo = new ComboBox<>();
        groupCombo.setPromptText(LocalizationManager.get("groups"));
        groupCombo.setPrefWidth(160);
        groupCombo.getStyleClass().addAll("combo-btn", "combo-btn-primary");
        for (AcademicGroup g : new AcademicGroupService().findAll())
            groupCombo.getItems().add(g.getName());

        if (preSelectedCourse != null) courseCombo.setValue(preSelectedCourse);

        courseCombo.setOnAction(e -> updateTabContent());
        groupCombo.setOnAction(e -> updateTabContent());

        HBox row = new HBox(12, courseCombo, groupCombo);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private VBox buildTabs() {
        HBox tabRow = new HBox(0);
        tabRow.setAlignment(Pos.CENTER_LEFT);

        for (int i = 0; i < tabNames.length; i++) {
            final int idx = i;

            Label label = new Label(tabNames[i]);
            label.setStyle(i == activeTab ? ACTIVE_TAB_STYLE : INACTIVE_TAB_STYLE);
            label.setPadding(new Insets(0, 0, 8, 0));
            label.setOnMouseClicked(e -> selectTab(idx));

            Region underline = new Region();
            underline.setStyle(i == activeTab ? ACTIVE_UNDERLINE : INACTIVE_UNDERLINE);
            underline.setPrefWidth(80);

            VBox tabCell = new VBox(0, label, underline);
            tabCell.setPadding(new Insets(0, 24, 0, 0));

            tabLabels[i] = label;
            tabUnderlines[i] = underline;
            tabRow.getChildren().add(tabCell);
        }

        Separator sep = new Separator();
        sep.setMaxWidth(Double.MAX_VALUE);

        return new VBox(0, tabRow, sep);
    }

    private void selectTab(int idx) {
        activeTab = idx;
        for (int i = 0; i < tabNames.length; i++) {
            tabLabels[i].setStyle(i == idx ? ACTIVE_TAB_STYLE : INACTIVE_TAB_STYLE);
            tabUnderlines[i].setStyle(i == idx ? ACTIVE_UNDERLINE : INACTIVE_UNDERLINE);
        }
        updateTabContent();
    }

    private void updateTabContent() {
        contentArea.getChildren().clear();

        if (courseCombo.getValue() == null) {
            Label hint = new Label(LocalizationManager.get("chooseCourse"));
            hint.setStyle("-fx-text-fill: #6B7280; -fx-font-size: 14px;");
            StackPane.setAlignment(hint, Pos.TOP_LEFT);
            contentArea.getChildren().add(hint);
            return;
        }

        String course = courseCombo.getValue();
        String group  = groupCombo.getValue() != null ? groupCombo.getValue() : "";

        Node tabContent = switch (activeTab) {
            case 0  -> GradesTab.build(course, group);
            case 1  -> AssessmentsTab.build(course);
            default -> NotesTab.build(course, group);
        };
        StackPane.setAlignment(tabContent, Pos.TOP_LEFT);
        contentArea.getChildren().add(tabContent);
    }

}
