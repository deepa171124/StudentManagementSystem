import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.sql.*;

public class Main extends Application {
    // Database connection URL
    private final String url = "jdbc:sqlite:project.db";

    // Colorful CSS Styling
    private final String CSS = "data:text/css," + 
            "-fx-background-color: #2c3e50;" +
            ".label { -fx-text-fill: #ecf0f1; -fx-font-weight: bold; -fx-font-size: 18px; }" +
            ".button { -fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand; }" +
            ".button:hover { -fx-background-color: #2980b9; }" +
            ".text-field { -fx-background-color: #34495e; -fx-text-fill: white; -fx-prompt-text-fill: #95a5a6; }";

    @Override
    public void start(Stage stage) {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.println("SQLite JDBC Driver not found.");
        }
        showDashboard(stage); // Launch Screen 1
    }

    // SCREEN 1: Dashboard (Navigation)
    private void showDashboard(Stage stage) {
        Label title = new Label("🎓 STUDENT MANAGEMENT SYSTEM");
        Button btnAdd = new Button("➕ Add New Student");
        Button btnManage = new Button("⚙️ Manage Records (View/Edit/Del)");

        btnAdd.setPrefWidth(250);
        btnManage.setPrefWidth(250);

        btnAdd.setOnAction(e -> showAddScreen(stage));
        btnManage.setOnAction(e -> showManageScreen(stage));

        VBox layout = new VBox(20, title, btnAdd, btnManage);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: #2c3e50;");

        Scene scene = new Scene(layout, 450, 400);
        scene.getStylesheets().add(CSS);
        stage.setScene(scene);
        stage.setTitle("QA4 - Dashboard");
        stage.show();
    }

    // SCREEN 2: Add Student (Insert Operation)
    private void showAddScreen(Stage stage) {
        Label head = new Label("Register New Student");
        TextField nameField = new TextField(); nameField.setPromptText("Enter Full Name");
        TextField emailField = new TextField(); emailField.setPromptText("Enter Email Address");

        Button saveBtn = new Button("💾 Save Record");
        saveBtn.setStyle("-fx-background-color: #27ae60;"); // Green color
        Button backBtn = new Button("⬅ Back to Dashboard");

        saveBtn.setOnAction(e -> {
            if (nameField.getText().isEmpty() || emailField.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please fill all fields!").show();
                return;
            }
            try (Connection conn = DriverManager.getConnection(url);
                 PreparedStatement ps = conn.prepareStatement("INSERT INTO Students(name, email) VALUES(?,?)")) {
                ps.setString(1, nameField.getText());
                ps.setString(2, emailField.getText());
                ps.executeUpdate();

                new Alert(Alert.AlertType.INFORMATION, "Student " + nameField.getText() + " Saved!").show();
                nameField.clear(); emailField.clear();
            } catch (SQLException ex) {
                new Alert(Alert.AlertType.ERROR, "Database Error: " + ex.getMessage()).show();
            }
        });

        backBtn.setOnAction(e -> showDashboard(stage));
        VBox layout = new VBox(15, head, nameField, emailField, saveBtn, backBtn);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(25));
        layout.setStyle("-fx-background-color: #2c3e50;");

        Scene scene = new Scene(layout, 450, 400);
        scene.getStylesheets().add(CSS);
        stage.setScene(scene);
    }

    // SCREEN 3: Management (Read, Update, Delete)
    private void showManageScreen(Stage stage) {
        TextArea displayArea = new TextArea();
        displayArea.setEditable(false);

        TextField idIn = new TextField(); idIn.setPromptText("Enter Student ID");
        TextField nameUpdate = new TextField(); nameUpdate.setPromptText("New Name for Update");

        Button readBtn = new Button("🔍 Refresh List");
        Button upBtn = new Button("✏️ Update Name");
        upBtn.setStyle("-fx-background-color: #f39c12;"); // Orange color
        Button delBtn = new Button("🗑️ Delete Student");
        delBtn.setStyle("-fx-background-color: #e74c3c;"); // Red color
        Button backBtn = new Button("⬅ Back");

        // READ (Select)
        readBtn.setOnAction(e -> {
            displayArea.clear();
            try (Connection conn = DriverManager.getConnection(url);
                 ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM Students")) {
                while(rs.next()) {
                    displayArea.appendText("ID: " + rs.getInt("id") + " | Name: " + rs.getString("name") + "\n");
                }
            } catch (SQLException ex) { ex.printStackTrace(); }
        });

        // UPDATE
        upBtn.setOnAction(e -> {
            try (Connection conn = DriverManager.getConnection(url);
                 PreparedStatement ps = conn.prepareStatement("UPDATE Students SET name = ? WHERE id = ?")) {
                ps.setString(1, nameUpdate.getText());
                ps.setInt(2, Integer.parseInt(idIn.getText()));
                ps.executeUpdate();
                new Alert(Alert.AlertType.INFORMATION, "Record Updated!").show();
                readBtn.fire();
            } catch (Exception ex) { new Alert(Alert.AlertType.ERROR, "Invalid ID or Name").show(); }
        });

        // DELETE
        delBtn.setOnAction(e -> {
            try (Connection conn = DriverManager.getConnection(url);
                 PreparedStatement ps = conn.prepareStatement("DELETE FROM Students WHERE id = ?")) {
                ps.setInt(1, Integer.parseInt(idIn.getText()));
                ps.executeUpdate();
                new Alert(Alert.AlertType.INFORMATION, "Record Deleted!").show();
                readBtn.fire();
            } catch (Exception ex) { new Alert(Alert.AlertType.ERROR, "Invalid ID").show(); }
        });

        backBtn.setOnAction(e -> showDashboard(stage));

        VBox layout = new VBox(10, readBtn, displayArea, idIn, nameUpdate, upBtn, delBtn, backBtn);
        layout.setPadding(new Insets(15));
        layout.setStyle("-fx-background-color: #2c3e50;");

        Scene scene = new Scene(layout, 500, 650);
        scene.getStylesheets().add(CSS);
        stage.setScene(scene);
    }

    public static void main(String[] args) { launch(args); }
}