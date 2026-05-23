package LMS;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.*;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.*;
import javafx.animation.*;
import javafx.util.Duration;
import javafx.scene.Cursor;
import java.text.SimpleDateFormat;
import java.util.*;

// ============================================================
//  Library Management System — Full JavaFX UI
//  All backend (Library, Book, Borrower, Clerk, Librarian,
//  Loan, HoldRequest) wired directly. No DB needed to start.
// ============================================================
public class MainApp extends Application {

    // ── Singleton library backend ──────────────────────────
    private final Library lib = Library.getInstance();

    // ── Shared active staff (set at login) ─────────────────
    private Staff activeStaff = null;   // Clerk or Librarian logged in

    // ── Primary stage reference ─────────────────────────────
    private Stage primaryStage;

    // ── Date formatter ──────────────────────────────────────
    private static final SimpleDateFormat SDF = new SimpleDateFormat("dd-MMM-yyyy");

    // ===========================================================
    //  BOOTSTRAP
    // ===========================================================
    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        primaryStage.setTitle("Library Management System");
        primaryStage.setMinWidth(980);
        primaryStage.setMinHeight(660);

        // ── Seed the library with config + sample data ──────
        lib.setName("FAST Library");
        lib.setFine(20);                 // Rs 20/day fine
        lib.setRequestExpiry(7);         // hold expires in 7 days
        lib.setReturnDeadline(14);       // 14 days to return

        // ── Connect to the Database instead of using fake data ──────
        try {
            java.sql.Connection con = lib.makeConnection();
            if (con != null) {
                lib.populateLibrary(con);
                System.out.println("Successfully loaded data from the Database!");
            } else {
                System.out.println("Could not connect to Database. Falling back to seed data.");
                seedSampleData();
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error reading from Database. Falling back to seed data.");
            seedSampleData();
        }

        showLoginScreen();
        primaryStage.show();
    }

    // ===========================================================
    //  SAVE TO DATABASE ON EXIT
    // ===========================================================
    @Override
    public void stop() {
        System.out.println("Saving changes to database...");
        try {
            java.sql.Connection con = lib.makeConnection();
            if (con != null) {
                lib.fillItBack(con);
                System.out.println("✓ All changes saved successfully!");
            }
        } catch (Exception e) {
            System.out.println("✗ Failed to save changes to database.");
            e.printStackTrace();
        }
    }

    // ===========================================================
    //  SEED DATA  (replaces DB for demo — remove if using DB)
    // ===========================================================
    private void seedSampleData() {
        // Admin/librarian
        Librarian lib1 = new Librarian(-1, "Dr. Ayesha Khan", "Library Office", 3001, 75000, -1);
        Librarian.addLibrarian(lib1);

        // Clerks
        lib.addClerk(new Clerk(-1, "Bilal Ahmed", "Counter 1", 3002, 35000, -1));
        lib.addClerk(new Clerk(-1, "Sara Malik",  "Counter 2", 3003, 35000, -1));

        // Borrowers
        lib.addBorrower(new Borrower(-1, "Ali Hassan",    "Block A, FAST", 5001));
        lib.addBorrower(new Borrower(-1, "Fatima Noor",   "Block B, FAST", 5002));
        lib.addBorrower(new Borrower(-1, "Usman Tariq",   "Block C, FAST", 5003));

        // Books
        lib.addBookinLibrary(new Book(-1, "Clean Code",        "Programming",       "Robert C. Martin", false));
        lib.addBookinLibrary(new Book(-1, "Design Patterns",   "Software Eng.",     "Gang of Four",     false));
        lib.addBookinLibrary(new Book(-1, "Effective Java",    "Programming",       "Joshua Bloch",     false));
        lib.addBookinLibrary(new Book(-1, "The Pragmatic Programmer", "Engineering","Hunt & Thomas",    false));
        lib.addBookinLibrary(new Book(-1, "Introduction to Algorithms", "CS",       "CLRS",             false));
        lib.addBookinLibrary(new Book(-1, "Database Systems",  "Databases",         "Ramakrishnan",     false));
    }

    // ===========================================================
    //  CSS STYLESHEET (injected in-code for single-file delivery)
    // ===========================================================
// ==========================================
// REPLACE ONLY YOUR CSS STRING IN MainApp.java
// APPLE CLEAN DARK GLASS UI
// ==========================================

// =====================================================
// REPLACE YOUR OLD CSS STRING ONLY
// (private static final String CSS = """ ... """;
// =====================================================

    // ==========================================
    // REPLACE YOUR CSS STRING WITH THIS
    // AURORA GLASS PREMIUM UI
    // ==========================================
// ==========================================
    // REPLACE YOUR CSS STRING WITH THIS
    // AURORA GLASS PREMIUM UI (PORTAL FIXES)
    // ==========================================
// ==========================================
    // REPLACE YOUR CSS STRING WITH THIS
    // MIDNIGHT OBSIDIAN (ULTRA PREMIUM UI)
    // ==========================================
// ==========================================
    // REPLACE YOUR CSS STRING WITH THIS
    // SNOW UI (APPLE/GOOGLE CLEAN LIGHT THEME)
    // ==========================================
    private static final String CSS = """
.root{
    -fx-font-family: "-apple-system", "BlinkMacSystemFont", "Inter", "Segoe UI", sans-serif;
    /* Apple-esque subtle off-white background */
    -fx-background-color: #F5F5F7; 
}

/* =====================================================
   VIEWPORTS & SCROLLBAR FIXES 
===================================================== */
.scroll-pane,
.scroll-pane > .viewport {
    -fx-background-color: transparent;
}

.scroll-bar:vertical, .scroll-bar:horizontal,
.scroll-bar .track, .scroll-bar .track-background {
    -fx-background-color: transparent;
    -fx-border-color: transparent;
}

.scroll-bar .thumb {
    -fx-background-color: rgba(0, 0, 0, 0.15);
    -fx-background-radius: 10;
}
.scroll-bar .thumb:hover {
    -fx-background-color: rgba(0, 0, 0, 0.25);
}

/* =====================================================
   TEXT & TYPOGRAPHY (High contrast dark grey/black)
===================================================== */
.h1 { -fx-font-size: 34; -fx-font-weight: 800; -fx-text-fill: #111827; -fx-letter-spacing: -0.5; }
.h2 { -fx-font-size: 26; -fx-font-weight: 700; -fx-text-fill: #111827; -fx-letter-spacing: -0.5; }
.h3 { -fx-font-size: 19; -fx-font-weight: 600; -fx-text-fill: #1F2937; }
.dim { -fx-text-fill: #6B7280; -fx-font-size: 14; }
.label-cap { -fx-text-fill: #6B7280; -fx-font-size: 12; -fx-font-weight: bold; -fx-letter-spacing: 0.5; }

/* =====================================================
   CARDS & SURFACES (Pure white with soft, wide shadows)
===================================================== */
.card {
    -fx-background-color: #FFFFFF;
    -fx-background-radius: 16;
    -fx-border-radius: 16;
    -fx-border-color: #E5E7EB;
    -fx-padding: 30;
    -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.04), 20, 0, 4, 8);
}
.card-sub { -fx-text-fill: #007AFF; }

.login-card {
    -fx-background-color: #FFFFFF;
    -fx-background-radius: 20;
    -fx-border-radius: 20;
    -fx-border-color: #E5E7EB;
    -fx-padding: 40;
    -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.08), 30, 0, 10, 15);
}

.login-sidebar {
    -fx-background-color: #F9FAFB;
    -fx-border-color: #E5E7EB;
    -fx-border-width: 0 1 0 0;
}

/* =====================================================
   INPUTS (Crisp white with focus rings)
===================================================== */
.input {
    -fx-background-color: #FFFFFF;
    -fx-text-fill: #111827;
    -fx-prompt-text-fill: #9CA3AF;
    -fx-background-radius: 10;
    -fx-border-radius: 10;
    -fx-border-color: #D1D5DB;
    -fx-padding: 12 16;
    -fx-font-size: 14;
}

.input:focused {
    -fx-border-color: #007AFF;
    -fx-effect: dropshadow(gaussian, rgba(0, 122, 255, 0.2), 6, 0, 0, 0);
}

/* =====================================================
   BUTTONS (System Blue & Soft Greys)
===================================================== */
.btn-gold {
    /* Renamed functionally, but keeping class name for your Java code */
    -fx-background-color: #007AFF; /* Apple System Blue */
    -fx-text-fill: white;
    -fx-font-weight: bold;
    -fx-background-radius: 10;
    -fx-padding: 12 22;
    -fx-font-size: 14;
    -fx-cursor: hand;
    -fx-effect: dropshadow(gaussian, rgba(0, 122, 255, 0.25), 8, 0, 0, 3);
}

.btn-gold:hover {
    -fx-background-color: #0066CC;
}

.btn-ghost {
    -fx-background-color: #F3F4F6;
    -fx-text-fill: #374151;
    -fx-background-radius: 10;
    -fx-border-radius: 10;
    -fx-border-color: #E5E7EB;
    -fx-padding: 10 16;
    -fx-cursor: hand;
    -fx-font-weight: 500;
}

.btn-ghost:hover {
    -fx-background-color: #E5E7EB;
    -fx-border-color: #D1D5DB;
}

.btn-danger {
    -fx-background-color: #FF3B30;
    -fx-text-fill: white;
    -fx-font-weight: bold;
    -fx-background-radius: 10;
    -fx-padding: 12 20;
    -fx-effect: dropshadow(gaussian, rgba(255, 59, 48, 0.25), 8, 0, 0, 3);
}

.btn-danger:hover {
    -fx-background-color: #D70015;
}

/* =====================================================
   SIDEBAR & NAVIGATION
===================================================== */
.topbar {
    -fx-background-color: #FFFFFF;
    -fx-border-color: #E5E7EB;
    -fx-border-width: 0 0 1 0;
    -fx-min-height: 68;
    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.02), 5, 0, 0, 2);
}

.sb-btn {
    -fx-background-color: transparent;
    -fx-text-fill: #6B7280;
    -fx-padding: 11 16;
    -fx-background-radius: 8;
    -fx-alignment: CENTER_LEFT;
    -fx-font-size: 14;
    -fx-font-weight: 500;
    -fx-cursor: hand;
}

.sb-btn:hover {
    -fx-background-color: #F3F4F6;
    -fx-text-fill: #111827;
}

.sb-btn-active {
    -fx-background-color: #EFF6FF;
    -fx-text-fill: #007AFF;
    -fx-font-weight: bold;
}

.sb-section {
    -fx-text-fill: #9CA3AF;
    -fx-font-size: 11;
    -fx-font-weight: 800;
    -fx-padding: 12 0 6 6;
}

/* =====================================================
   TABLES & LISTS
===================================================== */
.tbl {
    -fx-background-color: #FFFFFF;
    -fx-background-radius: 12;
    -fx-border-radius: 12;
    -fx-border-color: #E5E7EB;
    -fx-padding: 1;
}

.tbl .column-header-background {
    -fx-background-color: #F9FAFB;
    -fx-background-radius: 11 11 0 0;
    -fx-border-color: #E5E7EB;
    -fx-border-width: 0 0 1 0;
}

.tbl .column-header .label {
    -fx-text-fill: #6B7280;
    -fx-font-weight: 600;
}

.tbl .table-row-cell {
    -fx-background-color: transparent;
    -fx-border-color: #F3F4F6;
    -fx-border-width: 0 0 1 0;
}

.tbl .table-row-cell:odd {
    -fx-background-color: #F9FAFB;
}

.tbl .table-row-cell:selected, .list-view .list-cell:selected {
    -fx-background-color: #EFF6FF;
}

.tbl .table-cell { -fx-text-fill: #374151; -fx-padding: 10 12; }

.list-view { -fx-background-color: transparent; -fx-border-color: #E5E7EB; -fx-border-radius: 8;}
.list-view .list-cell { -fx-background-color: transparent; -fx-text-fill: #374151; -fx-padding: 8 12; }

/* =====================================================
   TAGS, INFO BOXES & TOASTS (Pastel light backgrounds)
===================================================== */
.tag-admin { -fx-background-color: #FEF3C7; -fx-text-fill: #D97706; -fx-background-radius: 6; -fx-padding: 4 10; -fx-font-weight: bold; }
.tag-librarian { -fx-background-color: #EDE9FE; -fx-text-fill: #7C3AED; -fx-background-radius: 6; -fx-padding: 4 10; -fx-font-weight: bold; }
.tag-clerk { -fx-background-color: #D1FAE5; -fx-text-fill: #059669; -fx-background-radius: 6; -fx-padding: 4 10; -fx-font-weight: bold; }

.info-box {
    -fx-background-color: #F9FAFB;
    -fx-background-radius: 12;
    -fx-border-radius: 12;
    -fx-border-color: #E5E7EB;
    -fx-padding: 18;
}

.info-row {
    -fx-text-fill: #374151;
}

.toast-ok { -fx-background-color: #34C759; -fx-padding: 14 20; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0, 0, 4); }
.toast-err { -fx-background-color: #FF3B30; -fx-padding: 14 20; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0, 0, 4); }
.toast-lbl { -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14; }

/* Dashboard Big Numbers */
.fine-big { -fx-font-size:28; -fx-font-weight:bold; -fx-text-fill:#111827; }
""";

    // ===========================================================
    //  TOAST NOTIFICATION  (slides in top-right)
    // ===========================================================
    private Pane toastLayer;   // overlay pane on each scene

    private void showToast(String msg, boolean success) {
        if (toastLayer == null) return;
        Label lbl = new Label((success ? "✓  " : "✗  ") + msg);
        lbl.getStyleClass().addAll("toast-lbl");

        HBox toast = new HBox(lbl);
        toast.getStyleClass().add(success ? "toast-ok" : "toast-err");
        toast.setAlignment(Pos.CENTER_LEFT);

        toastLayer.getChildren().add(toast);
        Platform.runLater(() -> {
            double w = toastLayer.getWidth();
            toast.setLayoutX(w - 380);
            toast.setLayoutY(16);

            FadeTransition ft = new FadeTransition(Duration.millis(300), toast);
            ft.setFromValue(0); ft.setToValue(1); ft.play();

            PauseTransition pt = new PauseTransition(Duration.seconds(2.8));
            pt.setOnFinished(e -> {
                FadeTransition out = new FadeTransition(Duration.millis(400), toast);
                out.setToValue(0);
                out.setOnFinished(ev -> toastLayer.getChildren().remove(toast));
                out.play();
            });
            pt.play();
        });
    }

    // ===========================================================
    //  SCENE BUILDER  (wraps content + toast layer)
    // ===========================================================
    // Replace ONLY your buildScene(...) method inside MainApp.java with this fixed version

    // ===========================================================
    //  SCENE BUILDER (FIXED CSS LOADING)
    // ===========================================================
    private Scene buildScene(Node content, double w, double h) {
        toastLayer = new Pane();
        toastLayer.setMouseTransparent(true);
        toastLayer.setPickOnBounds(false);

        StackPane root = new StackPane(content, toastLayer);

        // ADD THIS LINE:
        root.setStyle("-fx-background-color: #F5F5F7;");

        Scene sc = new Scene(root, w, h);

        // FIXED: Use Base64 encoding to prevent space/formatting corruption
        String base64Css = java.util.Base64.getEncoder().encodeToString(
                CSS.getBytes(java.nio.charset.StandardCharsets.UTF_8)
        );

        sc.getStylesheets().add("data:text/css;base64," + base64Css);

        return sc;
    }
    // ===========================================================
    //  LOGIN SCREEN
    // ===========================================================
// ===========================================================
    //  LOGIN SCREEN
    // ===========================================================
    private void showLoginScreen() {
        // ── Left brand panel ──────────────────────────────────
        VBox sidebar = new VBox(16);
        sidebar.getStyleClass().add("login-sidebar");
        sidebar.setPadding(new Insets(56, 44, 44, 44));
        sidebar.setPrefWidth(370);

        Label icon  = new Label("📚"); icon.setStyle("-fx-font-size:54;");
        Label brand = new Label("Library\nManagement\nSystem");
        brand.setStyle("-fx-font-size:34; -fx-font-weight:bold; -fx-text-fill:#007AFF; -fx-line-spacing:4;");
        brand.setWrapText(true);
        Label sub = new Label("Your gateway to knowledge");
        sub.setStyle("-fx-font-size:13; -fx-text-fill:#6B7280; -fx-font-style:italic;");

        Region sp = new Region(); VBox.setVgrow(sp, Priority.ALWAYS);

        String[] features = {"📖  Manage Books", "👥  Track Borrowers", "💰  Monitor Fines", "🔒  Role-Based Access"};
        VBox feats = new VBox(10);
        for (String f : features) {
            Label fl = new Label(f); fl.setStyle("-fx-text-fill:#6B7280; -fx-font-size:13;");
            feats.getChildren().add(fl);
        }

        sidebar.getChildren().addAll(icon, brand, sub, sp, feats);

        // ── Right login card ───────────────────────────────────
        VBox card = new VBox(8);
        card.getStyleClass().add("login-card");
        card.setPadding(new Insets(48));
        card.setMaxWidth(410);
        card.setAlignment(Pos.TOP_LEFT);

        Label heading = new Label("Sign In"); heading.getStyleClass().add("h1");
        Label subHd   = new Label("Enter your ID to access the portal"); subHd.getStyleClass().add("dim");

        Region gap1 = new Region(); gap1.setPrefHeight(18);

        Label lbId = new Label("YOUR ID"); lbId.getStyleClass().add("label-cap");
        TextField tfId = new TextField(); tfId.getStyleClass().add("input");
        tfId.setPromptText("Enter your staff or admin ID");

        Label lbPw = new Label("PASSWORD (= your ID by default)"); lbPw.getStyleClass().add("label-cap");
        PasswordField pfPw = new PasswordField(); pfPw.getStyleClass().add("input");
        pfPw.setPromptText("Enter your password");

        Label errLabel = new Label(""); errLabel.setStyle("-fx-text-fill:#FF3B30; -fx-font-size:12;");

        Region gap2 = new Region(); gap2.setPrefHeight(10);

        Button btnLogin = new Button("Sign In  →"); btnLogin.getStyleClass().add("btn-gold");
        btnLogin.setMaxWidth(Double.MAX_VALUE);

        Separator sep = new Separator(); sep.setStyle("-fx-background-color:#E5E7EB;");

        Button btnAdmin = new Button("🔑  Admin / Librarian Access");
        btnAdmin.getStyleClass().add("btn-ghost"); btnAdmin.setMaxWidth(Double.MAX_VALUE);

        Label footNote = new Label("LMS v2.0  ·  All staff IDs shown on seed");
        footNote.setStyle("-fx-text-fill:#9CA3AF; -fx-font-size:11;");

        card.getChildren().addAll(
                heading, subHd, gap1,
                lbId, tfId, lbPw, pfPw,
                errLabel, gap2,
                btnLogin, new Region(), sep, new Region(), btnAdmin,
                new Region(), footNote
        );

        // ── Login action ───────────────────────────────────────
        Runnable doLogin = () -> {
            String idStr = tfId.getText().trim();
            String pwStr = pfPw.getText().trim();
            if (idStr.isEmpty()) { errLabel.setText("Please enter your ID."); return; }
            try {
                int id = Integer.parseInt(idStr);
                Person p = Library.persons.stream().filter(x -> x.getID() == id).findFirst().orElse(null);
                if (p == null && Library.librarian != null && Library.librarian.getID() == id)
                    p = Library.librarian;
                if (p == null) { errLabel.setText("ID not found. Check the seed IDs."); return; }
                if (!pwStr.isEmpty() && !p.getPassword().equals(pwStr)) {
                    errLabel.setText("Incorrect password."); return;
                }
                final Person person = p;
                if (p instanceof Librarian lib1) {
                    activeStaff = lib1;
                    showLibrarianPortal(lib1);
                } else if (p instanceof Clerk c) {
                    activeStaff = c;
                    showClerkPortal(c);
                } else {
                    errLabel.setText("Borrowers cannot log in as staff. Use a Clerk or Librarian ID.");
                }
            } catch (NumberFormatException ex) {
                errLabel.setText("ID must be a number.");
            }
        };

        btnLogin.setOnAction(e -> doLogin.run());
        pfPw.setOnAction(e -> doLogin.run());

        btnAdmin.setOnAction(e -> showAdminLoginDialog());

        // ── Hint panel (shows seeded IDs) ─────────────────────
        VBox hintBox = new VBox(6);
        hintBox.getStyleClass().add("info-box"); // FIX: Used CSS class instead of hardcoded dark colors
        Label hTitle = new Label("🔑  Quick Login Reference"); hTitle.setStyle("-fx-font-size:11; -fx-font-weight:bold; -fx-text-fill:#6B7280;");
        hintBox.getChildren().add(hTitle);
        // Print all IDs for easy access
        if (Library.librarian != null) {
            Label l = new Label("Librarian: " + Library.librarian.getName() + "  (ID " + Library.librarian.getID() + ")");
            l.setStyle("-fx-font-size:11; -fx-text-fill:#007AFF;");
            hintBox.getChildren().add(l);
        }
        for (Person p : Library.persons) {
            if (p instanceof Clerk c) {
                Label l = new Label("Clerk: " + c.getName() + "  (ID " + c.getID() + ")");
                l.setStyle("-fx-font-size:11; -fx-text-fill:#374151;");
                hintBox.getChildren().add(l);
            }
        }
        card.getChildren().add(hintBox);

// ── Assemble ───────────────────────────────────────────
        VBox right = new VBox(); right.setAlignment(Pos.CENTER); VBox.setVgrow(right, Priority.ALWAYS);
        HBox.setHgrow(right, Priority.ALWAYS);
        right.getChildren().add(card);
        right.setStyle("-fx-background-color: transparent;"); // FIX: Removed #0d1117

        HBox root = new HBox(sidebar, right);

        // ADD THIS LINE:
        root.setStyle("-fx-background-color: #F5F5F7;");

        // Animate card in
        card.setOpacity(0); card.setTranslateY(30);
        FadeTransition ft = new FadeTransition(Duration.millis(550), card); ft.setToValue(1);
        TranslateTransition tt = new TranslateTransition(Duration.millis(550), card); tt.setToY(0);
        ft.play(); tt.play();

        Scene sc = buildScene(root, 900, 640);
        primaryStage.setScene(sc);
    }

    // ── Admin password dialog ──────────────────────────────────
    private void showAdminLoginDialog() {
        Dialog<String> d = new Dialog<>();
        d.setTitle("Administrative Access");
        d.setHeaderText("Enter Admin Password");
        ButtonType ok = new ButtonType("Enter", ButtonBar.ButtonData.OK_DONE);
        d.getDialogPane().getButtonTypes().addAll(ok, ButtonType.CANCEL);
        PasswordField pf = new PasswordField(); pf.setPromptText("Password  (default: lib)");
        pf.setStyle("-fx-background-color:#1c2333; -fx-text-fill:#e2e8f0; -fx-font-size:14; -fx-padding:9 13; -fx-background-radius:8;");
        d.getDialogPane().setContent(pf);
        d.getDialogPane().setStyle("-fx-background-color:#161b27;");
        d.setResultConverter(btn -> btn == ok ? pf.getText() : null);
        d.showAndWait().ifPresent(pw -> {
            if ("lib".equals(pw)) {
                showAdminPortal();
            } else {
                showToast("Incorrect admin password", false);
            }
        });
    }

    // ===========================================================
    //  SHARED PORTAL SKELETON
    // ===========================================================
    private record PortalConfig(String role, String tagStyle, String name) {}

    /** Builds topbar + sidebar + content split. Returns content StackPane. */
    /** Builds topbar + sidebar + content split. Returns content StackPane. */
    private BorderPane buildPortalShell(PortalConfig cfg, VBox sidebarContent, Runnable onLogout) {
        // ── Top bar ───────────────────────────────────────────
        Label appLabel = new Label("📚  Library Management System");
        appLabel.setStyle("-fx-font-size:15; -fx-font-weight:bold; -fx-text-fill:#111827;");
        Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS);
        Label user = new Label(cfg.name()); user.setStyle("-fx-text-fill:#6B7280; -fx-font-size:13;");
        Label tag  = new Label(cfg.role());  tag.getStyleClass().add(cfg.tagStyle());
        Button logout = new Button("Logout"); logout.getStyleClass().add("btn-logout");
        logout.setOnAction(e -> { activeStaff = null; onLogout.run(); });

        HBox topbar = new HBox(14, appLabel, sp, user, tag, logout);
        topbar.getStyleClass().add("topbar");
        topbar.setAlignment(Pos.CENTER_LEFT);
        topbar.setPadding(new Insets(0, 24, 0, 24));

        // ── Sidebar scroll ─────────────────────────────────────
        ScrollPane sbScroll = new ScrollPane(sidebarContent);
        sbScroll.setFitToWidth(true); sbScroll.setPrefWidth(240);
        // FIX: Removed dark backgrounds and borders
        sbScroll.setStyle("-fx-background-color: transparent; -fx-border-color:transparent #E5E7EB transparent transparent; -fx-border-width:0 1 0 0;");
        sbScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        // ── Shell ──────────────────────────────────────────────
        BorderPane shell = new BorderPane();
        shell.setTop(topbar);
        shell.setLeft(sbScroll);
        shell.setStyle("-fx-background-color: transparent;"); // FIX: Removed #0d1117
        return shell;
    }

    /** Wraps panel into scroll + the main center area */
    private ScrollPane wrapContent(Node content) {
        VBox wrapper = new VBox(content);
        wrapper.setPadding(new Insets(28));
        wrapper.setStyle("-fx-background-color: transparent;"); // FIX: Removed #0d1117
        ScrollPane sp = new ScrollPane(wrapper);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background-color: transparent;"); // FIX: Removed #0d1117
        return sp;
    }

    // Helper: switch active panel
    private void setCenter(BorderPane shell, Node node) {
        shell.setCenter(wrapContent(node));
    }

    // ===========================================================
    //  ADMIN PORTAL
    // ===========================================================
    private void showAdminPortal() {
        Label[] sectionRef = {null};
        BorderPane[] shellRef = {null};

        // ── Sidebar ───────────────────────────────────────────
        VBox sb = makeSidebar();
        addSbSection(sb, "ADMIN PORTAL");
        Button[] btns = {
            makeSbBtn("➕  Add Clerk",            null),
            makeSbBtn("➕  Add Librarian",         null),
            makeSbBtn("📋  Issued Books History",  null),
            makeSbBtn("📚  All Books in Library",  null)
        };
        for (Button b : btns) sb.getChildren().add(b);

        BorderPane shell = buildPortalShell(
            new PortalConfig("ADMIN", "tag-admin", "Administrator"),
            sb, this::showLoginScreen
        );
        shellRef[0] = shell;

        // Panel builders
        btns[0].setOnAction(e -> { highlightSb(btns, btns[0]); setCenter(shell, buildAddClerkPanel(shell, btns)); });
        btns[1].setOnAction(e -> { highlightSb(btns, btns[1]); setCenter(shell, buildAddLibrarianPanel(shell, btns)); });
        btns[2].setOnAction(e -> { highlightSb(btns, btns[2]); setCenter(shell, buildIssuedHistoryPanel()); });
        btns[3].setOnAction(e -> { highlightSb(btns, btns[3]); setCenter(shell, buildAllBooksPanel(null)); });

        // Default view
        setCenter(shell, buildAdminHome(shell));

        Scene sc = buildScene(shell, 1080, 700);
        primaryStage.setScene(sc);
    }

    private Node buildAdminHome(BorderPane shell) {
        VBox v = new VBox(18); v.setPadding(new Insets(10, 0, 0, 0));
        Label t = new Label("Admin Dashboard"); t.getStyleClass().add("h2");
        // Stats
        long clerks = Library.persons.stream().filter(p -> p instanceof Clerk).count();
        long borrowers = Library.persons.stream().filter(p -> p instanceof Borrower).count();
        int books = lib.getBooks().size();
        HBox stats = new HBox(18,
                // Wired up Clerks to open the Clerk Info panel
                statCard("👔", "Clerks",    String.valueOf(clerks), () -> setCenter(shell, buildClerkInfoPanel())),
                // Wired up Borrowers to open the Borrower Info panel
                statCard("👥", "Borrowers", String.valueOf(borrowers), () -> setCenter(shell, buildBorrowerInfoPanel())),
                // Books already wired
                statCard("📚", "Books",     String.valueOf(books), () -> setCenter(shell, buildAllBooksPanel(null))),
                // Library name doesn't need a panel, so we leave it null
                statCard("📖", "Library",   lib.getLibraryName(), null)
        );
        v.getChildren().addAll(t, stats);
        return v;
    }

    private VBox statCard(String icon, String lbl, String val, Runnable onClick) {
        VBox c = new VBox(4);
        c.getStyleClass().add("card");
        c.setPrefWidth(180);

        Label ic = new Label(icon); ic.setStyle("-fx-font-size:28;");
        Label lb = new Label(lbl); lb.setStyle("-fx-text-fill:#6B7280; -fx-font-size:12;"); // Fixed grey for Snow UI
        Label vl = new Label(val); vl.setStyle("-fx-font-size:22; -fx-font-weight:bold; -fx-text-fill:#111827;"); // Fixed black for Snow UI

        c.getChildren().addAll(ic, lb, vl);

        // Add Click & Hover Animations if an action is provided
        if (onClick != null) {
            c.setCursor(Cursor.HAND);
            c.setOnMouseClicked(e -> onClick.run());

            c.setOnMouseEntered(e -> {
                ScaleTransition st = new ScaleTransition(Duration.millis(150), c);
                st.setToX(1.04); st.setToY(1.04); st.play();
            });
            c.setOnMouseExited(e -> {
                ScaleTransition st = new ScaleTransition(Duration.millis(150), c);
                st.setToX(1.0); st.setToY(1.0); st.play();
            });
        }
        return c;
    }

    private Node buildAddClerkPanel(BorderPane shell, Button[] btns) {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Add New Clerk"); title.getStyleClass().add("h3");
        Label sub = new Label("New clerk credentials"); sub.getStyleClass().add("card-sub");

        TextField tfName = inputField("Full Name");
        TextField tfAddr = inputField("Address");
        TextField tfPhone = inputField("Phone Number");
        TextField tfSalary = inputField("Salary (Rs)");
        Label status = new Label(); status.setWrapText(true);

        Button btn = new Button("Create Clerk Account"); btn.getStyleClass().add("btn-gold");
        btn.setOnAction(e -> {
            try {
                String name = tfName.getText().trim();
                String addr = tfAddr.getText().trim();
                int phone   = Integer.parseInt(tfPhone.getText().trim());
                double sal  = Double.parseDouble(tfSalary.getText().trim());
                if (name.isEmpty()) { status.setText("Name required."); return; }
                Clerk c = new Clerk(-1, name, addr, phone, sal, -1);
                lib.addClerk(c);
                showToast("Clerk '" + name + "' added — ID: " + c.getID() + ", Password: " + c.getPassword(), true);
                status.setText("✓  ID: " + c.getID() + "   Password: " + c.getPassword());
                status.setStyle("-fx-text-fill:#34c97e;");
                tfName.clear(); tfAddr.clear(); tfPhone.clear(); tfSalary.clear();
            } catch (NumberFormatException ex) { status.setText("Phone and Salary must be numbers."); status.setStyle("-fx-text-fill:#e05252;"); }
        });

        card.getChildren().addAll(title, sub, labeled("FULL NAME", tfName), labeled("ADDRESS", tfAddr),
            labeled("PHONE", tfPhone), labeled("SALARY", tfSalary), btn, status);
        return card;
    }

    private Node buildAddLibrarianPanel(BorderPane shell, Button[] btns) {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Add Librarian"); title.getStyleClass().add("h3");
        Label sub = new Label("Only one librarian allowed"); sub.getStyleClass().add("card-sub");

        TextField tfName = inputField("Full Name");
        TextField tfAddr = inputField("Address");
        TextField tfPhone = inputField("Phone Number");
        TextField tfSalary = inputField("Salary (Rs)");
        Label status = new Label(); status.setWrapText(true);

        Button btn = new Button("Create Librarian Account"); btn.getStyleClass().add("btn-gold");
        btn.setOnAction(e -> {
            try {
                String name = tfName.getText().trim();
                if (name.isEmpty()) { status.setText("Name required."); return; }
                Librarian l = new Librarian(-1, name, tfAddr.getText().trim(),
                    Integer.parseInt(tfPhone.getText().trim()),
                    Double.parseDouble(tfSalary.getText().trim()), -1);
                if (Librarian.addLibrarian(l)) {
                    showToast("Librarian '" + name + "' added — ID: " + l.getID(), true);
                    status.setText("✓  ID: " + l.getID() + "   Password: " + l.getPassword());
                    status.setStyle("-fx-text-fill:#34c97e;");
                } else {
                    showToast("Library already has a librarian!", false);
                    status.setText("✗  Only one librarian allowed.");
                    status.setStyle("-fx-text-fill:#e05252;");
                }
            } catch (NumberFormatException ex) { status.setText("Phone and Salary must be numbers."); status.setStyle("-fx-text-fill:#e05252;"); }
        });

        card.getChildren().addAll(title, sub, labeled("FULL NAME", tfName), labeled("ADDRESS", tfAddr),
            labeled("PHONE", tfPhone), labeled("SALARY", tfSalary), btn, status);
        return card;
    }

    private Node buildIssuedHistoryPanel() {
        VBox card = new VBox(14); card.getStyleClass().add("card");
        Label title = new Label("Issued Books History"); title.getStyleClass().add("h3");

        TableView<LoanRow> tbl = new TableView<>(); tbl.getStyleClass().add("tbl"); tbl.setMinHeight(400);
        tbl.getColumns().addAll(
            tcol("Book", "book", 200),
            tcol("Borrower", "borrower", 160),
            tcol("Issued By", "issuer", 130),
            tcol("Issue Date", "issueDate", 140),
            tcol("Return Date","returnDate",130),
            tcol("Fine Paid", "finePaid", 90)
        );

        ObservableList<LoanRow> rows = FXCollections.observableArrayList();
        for (Loan l : lib.getLoans()) rows.add(new LoanRow(l));
        tbl.setItems(rows);

        Button refresh = new Button("🔄 Refresh"); refresh.getStyleClass().add("btn-ghost");
        refresh.setOnAction(e -> { rows.clear(); for (Loan l : lib.getLoans()) rows.add(new LoanRow(l)); });

        card.getChildren().addAll(title, refresh, tbl);
        return card;
    }

    private Node buildAllBooksPanel(Button[] btns) {
        VBox card = new VBox(14); card.getStyleClass().add("card");
        Label title = new Label("All Books in Library"); title.getStyleClass().add("h3");

        TableView<BookRow> tbl = new TableView<>(); tbl.getStyleClass().add("tbl"); tbl.setMinHeight(400);
        tbl.getColumns().addAll(
            tcol("ID","id",60), tcol("Title","title",220),
            tcol("Author","author",180), tcol("Subject","subject",150),
            tcol("Status","status",100)
        );

        ObservableList<BookRow> rows = buildBookRows();
        tbl.setItems(rows);

        Button refresh = new Button("🔄 Refresh"); refresh.getStyleClass().add("btn-ghost");
        refresh.setOnAction(e -> { rows.setAll(buildBookRows()); });

        card.getChildren().addAll(title, refresh, tbl);
        return card;
    }

    private ObservableList<BookRow> buildBookRows() {
        ObservableList<BookRow> rows = FXCollections.observableArrayList();
        for (Book b : lib.getBooks()) rows.add(new BookRow(b));
        return rows;
    }

    // ===========================================================
    //  CLERK PORTAL
    // ===========================================================
    private void showClerkPortal(Clerk clerk) {
        BorderPane shell = buildClerkLibrarianShell(clerk, false);
        Scene sc = buildScene(shell, 1100, 720);
        primaryStage.setScene(sc);
    }

    // ===========================================================
    //  LIBRARIAN PORTAL
    // ===========================================================
    private void showLibrarianPortal(Librarian librarian) {
        BorderPane shell = buildClerkLibrarianShell(librarian, true);
        Scene sc = buildScene(shell, 1100, 720);
        primaryStage.setScene(sc);
    }

    /** Shared shell for Clerk & Librarian (librarian gets extra book panels) */
    private BorderPane buildClerkLibrarianShell(Staff staff, boolean isLibrarian) {
        String role      = isLibrarian ? "LIBRARIAN" : "CLERK";
        String tagStyle  = isLibrarian ? "tag-librarian" : "tag-clerk";

        VBox sb = makeSidebar();
        addSbSection(sb, "CIRCULATION");

        String[] labels = {
            "🔍  Search a Book",
            "📌  Place on Hold",
            "👤  Borrower Info",
            "💰  Check Fine",
            "📋  Hold Queue",
            "📤  Check Out Book",
            "📥  Check In Book",
            "🔄  Renew a Book",
            "➕  Add Borrower",
            "✏️  Update Borrower"
        };

        Button[] cbtns = new Button[labels.length];
        for (int i = 0; i < labels.length; i++) {
            cbtns[i] = makeSbBtn(labels[i], null);
            sb.getChildren().add(cbtns[i]);
        }

        Button[] lbtns = new Button[0];
        if (isLibrarian) {
            addSbSection(sb, "COLLECTION MGMT");
            String[] ll = { "📗  Add New Book", "🗑️  Remove a Book", "📝  Edit Book Info", "👔  Clerk Info" };
            lbtns = new Button[ll.length];
            for (int i = 0; i < ll.length; i++) {
                lbtns[i] = makeSbBtn(ll[i], "sb-accent");
                sb.getChildren().add(lbtns[i]);
            }
        }

        BorderPane shell = buildPortalShell(
            new PortalConfig(role, tagStyle, staff.getName()),
            sb, this::showLoginScreen
        );

        // Default home
        setCenter(shell, buildStaffHome(staff, isLibrarian, shell));

        // Wire Circulation buttons
        final Button[] allBtns = java.util.Arrays.copyOf(
            java.util.Arrays.copyOf(cbtns, cbtns.length + lbtns.length), cbtns.length + lbtns.length
        );
        System.arraycopy(lbtns, 0, allBtns, cbtns.length, lbtns.length);

        cbtns[0].setOnAction(e -> { hlAll(allBtns, cbtns[0]); setCenter(shell, buildSearchPanel()); });
        cbtns[1].setOnAction(e -> { hlAll(allBtns, cbtns[1]); setCenter(shell, buildHoldPanel(staff)); });
        cbtns[2].setOnAction(e -> { hlAll(allBtns, cbtns[2]); setCenter(shell, buildBorrowerInfoPanel()); });
        cbtns[3].setOnAction(e -> { hlAll(allBtns, cbtns[3]); setCenter(shell, buildFinePanel()); });
        cbtns[4].setOnAction(e -> { hlAll(allBtns, cbtns[4]); setCenter(shell, buildHoldQueuePanel()); });
        cbtns[5].setOnAction(e -> { hlAll(allBtns, cbtns[5]); setCenter(shell, buildCheckoutPanel(staff)); });
        cbtns[6].setOnAction(e -> { hlAll(allBtns, cbtns[6]); setCenter(shell, buildCheckinPanel(staff)); });
        cbtns[7].setOnAction(e -> { hlAll(allBtns, cbtns[7]); setCenter(shell, buildRenewPanel(staff)); });
        cbtns[8].setOnAction(e -> { hlAll(allBtns, cbtns[8]); setCenter(shell, buildAddBorrowerPanel()); });
        cbtns[9].setOnAction(e -> { hlAll(allBtns, cbtns[9]); setCenter(shell, buildUpdateBorrowerPanel()); });

        if (isLibrarian) {
            final Button[] lb = lbtns;
            lb[0].setOnAction(e -> { hlAll(allBtns, lb[0]); setCenter(shell, buildAddBookPanel()); });
            lb[1].setOnAction(e -> { hlAll(allBtns, lb[1]); setCenter(shell, buildRemoveBookPanel()); });
            lb[2].setOnAction(e -> { hlAll(allBtns, lb[2]); setCenter(shell, buildEditBookPanel()); });
            lb[3].setOnAction(e -> { hlAll(allBtns, lb[3]); setCenter(shell, buildClerkInfoPanel()); });
        }

        return shell;
    }

    private Node buildStaffHome(Staff staff, boolean isLibrarian, BorderPane shell) {
        VBox v = new VBox(18); v.setPadding(new Insets(8,0,0,0));
        Label t = new Label("Welcome, " + staff.getName()); t.getStyleClass().add("h2");
        Label role = new Label(isLibrarian ? "Librarian Portal" : "Clerk Portal");
        role.setStyle("-fx-text-fill:#7a8499; -fx-font-size:14;");

        int books = lib.getBooks().size();
        long available = lib.getBooks().stream().filter(b -> !b.getIssuedStatus()).count();
        long borrowers = Library.persons.stream().filter(p -> p instanceof Borrower).count();
        long clerks    = Library.persons.stream().filter(p -> p instanceof Clerk).count();

        HBox stats = new HBox(18,
                statCard("📚", "Total Books",  String.valueOf(books), () -> setCenter(shell, buildAllBooksPanel(null))),
                // Wire Available to Search Panel
                statCard("✅", "Available",    String.valueOf(available), () -> setCenter(shell, buildSearchPanel())),
                // Wire Issued to History Panel
                statCard("📤", "Issued",       String.valueOf(books - available), () -> setCenter(shell, buildIssuedHistoryPanel())),
                // Wire Borrowers to Borrower Info Panel
                statCard("👥", "Borrowers",    String.valueOf(borrowers), () -> setCenter(shell, buildBorrowerInfoPanel()))
        );

        // If librarian, add the Clerks card and wire it to the Clerk Info panel
        if (isLibrarian) {
            stats.getChildren().add(statCard("👔","Clerks", String.valueOf(clerks), () -> setCenter(shell, buildClerkInfoPanel())));
        }

        Label hint = new Label("Select an action from the sidebar to get started.");
        hint.setStyle("-fx-text-fill:#4a5368; -fx-font-size:13; -fx-font-style:italic;");

        v.getChildren().addAll(t, role, stats, hint);
        return v;
    }

    // ===========================================================
    //  SEARCH PANEL  ← wired to Library.searchForBooks equivalent
    // ===========================================================
    private Node buildSearchPanel() {
        VBox card = new VBox(14); card.getStyleClass().add("card");
        Label title = new Label("Search a Book"); title.getStyleClass().add("h3");

        ToggleGroup tg = new ToggleGroup();
        RadioButton rbTitle   = rb("By Title",   tg);
        RadioButton rbSubject = rb("By Subject", tg);
        RadioButton rbAuthor  = rb("By Author",  tg);
        rbTitle.setSelected(true);
        HBox rbRow = new HBox(20, rbTitle, rbSubject, rbAuthor);

        TextField tfQuery = inputField("Enter search term…");
        Button btnSearch  = new Button("Search"); btnSearch.getStyleClass().add("btn-gold");

        TableView<BookRow> tbl = new TableView<>(); tbl.getStyleClass().add("tbl"); tbl.setMinHeight(320);
        tbl.getColumns().addAll(tcol("ID","id",60), tcol("Title","title",230),
            tcol("Author","author",180), tcol("Subject","subject",160), tcol("Status","status",100));

        ObservableList<BookRow> rows = FXCollections.observableArrayList();
        tbl.setItems(rows);

        Runnable doSearch = () -> {
            String q = tfQuery.getText().trim().toLowerCase();
            if (q.isEmpty()) return;
            rows.clear();
            for (Book b : lib.getBooks()) {
                boolean match = rbTitle.isSelected()   ? b.getTitle().toLowerCase().contains(q)
                              : rbSubject.isSelected() ? b.getSubject().toLowerCase().contains(q)
                              :                          b.getAuthor().toLowerCase().contains(q);
                if (match) rows.add(new BookRow(b));
            }
            if (rows.isEmpty()) showToast("No books found for: " + tfQuery.getText(), false);
            else showToast(rows.size() + " book(s) found", true);
        };

        btnSearch.setOnAction(e -> doSearch.run());
        tfQuery.setOnAction(e -> doSearch.run());

        card.getChildren().addAll(title, rbRow, labeled("SEARCH QUERY", tfQuery), btnSearch, tbl);
        return card;
    }

    // ===========================================================
    //  PLACE ON HOLD
    // ===========================================================
    private Node buildHoldPanel(Staff staff) {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Place a Book on Hold"); title.getStyleClass().add("h3");

        TextField tfBorrId = inputField("Borrower ID");
        TextField tfBookId = inputField("Book ID");
        Label status = new Label(); status.setWrapText(true);

        Button btn = new Button("Place Hold"); btn.getStyleClass().add("btn-gold");
        btn.setOnAction(e -> {
            try {
                Borrower bor = findBorrower(Integer.parseInt(tfBorrId.getText().trim()));
                Book     bk  = findBook(Integer.parseInt(tfBookId.getText().trim()));
                if (bor == null) { status.setText("✗  Borrower ID not found."); status.setStyle("-fx-text-fill:#e05252;"); return; }
                if (bk  == null) { status.setText("✗  Book ID not found.");     status.setStyle("-fx-text-fill:#e05252;"); return; }
                bk.makeHoldRequest(bor);
                showToast("Book '" + bk.getTitle() + "' placed on hold for " + bor.getName(), true);
                status.setText("✓  Hold placed for " + bor.getName() + " on '" + bk.getTitle() + "'");
                status.setStyle("-fx-text-fill:#34c97e;");
            } catch (NumberFormatException ex) { status.setText("IDs must be numbers."); status.setStyle("-fx-text-fill:#e05252;"); }
        });

        card.getChildren().addAll(title, labeled("BORROWER ID", tfBorrId), labeled("BOOK ID", tfBookId), btn, status, buildBookListHint(), buildBorrowerListHint());
        return card;
    }

    // ===========================================================
    //  BORROWER INFO
    // ===========================================================
    private Node buildBorrowerInfoPanel() {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Borrower Personal Info"); title.getStyleClass().add("h3");

        TextField tfId = inputField("Enter Borrower ID");
        Button btn = new Button("Lookup"); btn.getStyleClass().add("btn-gold");

        VBox infoBox = new VBox(10); infoBox.getStyleClass().add("info-box"); infoBox.setVisible(false);
        Label lName = new Label(); Label lAddr = new Label(); Label lPhone = new Label();
        Label lBorr = new Label(); Label lHold = new Label();
        for (Label l : new Label[]{lName, lAddr, lPhone, lBorr, lHold}) { l.getStyleClass().add("info-row"); l.setWrapText(true); }
        infoBox.getChildren().addAll(lName, lAddr, lPhone, lBorr, lHold);

        btn.setOnAction(e -> {
            try {
                Borrower bor = findBorrower(Integer.parseInt(tfId.getText().trim()));
                if (bor == null) { showToast("Borrower ID not found", false); return; }
                lName.setText("👤  " + bor.getName());
                lAddr.setText("🏠  " + bor.getAddress());
                lPhone.setText("📞  " + bor.getPhoneNumber());
                lBorr.setText("📚  Borrowed books: " + bor.getBorrowedBooks().size());
                lHold.setText("📌  On-hold books: " + bor.getOnHoldBooks().size());
                infoBox.setVisible(true);
                showToast("Borrower info loaded", true);
            } catch (NumberFormatException ex) { showToast("ID must be a number", false); }
        });

        card.getChildren().addAll(title, labeled("BORROWER ID", tfId), btn, infoBox, buildBorrowerListHint());
        return card;
    }

    // ===========================================================
    //  FINE PANEL  ← wired to Library.computeFine2
    // ===========================================================
    private Node buildFinePanel() {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Check Total Fine"); title.getStyleClass().add("h3");

        TextField tfId = inputField("Enter Borrower ID");
        Button btn = new Button("Calculate Fine"); btn.getStyleClass().add("btn-gold");

        Label fineLabel = new Label(); fineLabel.getStyleClass().add("fine-big");

        TableView<FineRow> tbl = new TableView<>(); tbl.getStyleClass().add("tbl"); tbl.setMinHeight(250);
        tbl.getColumns().addAll(tcol("Book","book",220), tcol("Issued","issueDate",160),
            tcol("Returned","returnDate",160), tcol("Fine (Rs)","fine",100));
        ObservableList<FineRow> rows = FXCollections.observableArrayList();
        tbl.setItems(rows);

        btn.setOnAction(e -> {
            try {
                Borrower bor = findBorrower(Integer.parseInt(tfId.getText().trim()));
                if (bor == null) { showToast("Borrower not found", false); return; }
                rows.clear();
                double total = 0;
                for (Loan l : lib.getLoans()) {
                    if (l.getBorrower() == bor) {
                        double f = l.computeFine1();
                        total += f;
                        rows.add(new FineRow(l.getBook().getTitle(),
                            SDF.format(l.getIssuedDate()),
                            l.getReturnDate() != null ? SDF.format(l.getReturnDate()) : "Not returned",
                            String.format("Rs %.0f", f)));
                    }
                }
                fineLabel.setText("Total Fine: Rs " + String.format("%.0f", total));
                showToast("Fine calculated for " + bor.getName(), true);
            } catch (NumberFormatException ex) { showToast("ID must be a number", false); }
        });

        card.getChildren().addAll(title, labeled("BORROWER ID", tfId), btn, fineLabel, tbl);
        return card;
    }

    // ===========================================================
    //  HOLD QUEUE
    // ===========================================================
    private Node buildHoldQueuePanel() {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Hold Requests Queue"); title.getStyleClass().add("h3");

        TextField tfBookId = inputField("Enter Book ID");
        Button btn = new Button("View Queue"); btn.getStyleClass().add("btn-gold");

        ListView<String> lv = new ListView<>(); lv.getStyleClass().add("lv"); lv.setPrefHeight(280);

        btn.setOnAction(e -> {
            try {
                Book bk = findBook(Integer.parseInt(tfBookId.getText().trim()));
                if (bk == null) { showToast("Book ID not found", false); return; }
                lv.getItems().clear();
                List<HoldRequest> hrs = bk.getHoldRequests();
                if (hrs.isEmpty()) { lv.getItems().add("No hold requests for this book."); }
                else {
                    for (int i = 0; i < hrs.size(); i++) {
                        HoldRequest hr = hrs.get(i);
                        lv.getItems().add((i+1) + ".  " + hr.getBorrower().getName()
                            + "  (ID " + hr.getBorrower().getID() + ")  —  " + SDF.format(hr.getRequestDate()));
                    }
                }
                showToast("Queue loaded for '" + bk.getTitle() + "'", true);
            } catch (NumberFormatException ex) { showToast("ID must be a number", false); }
        });

        card.getChildren().addAll(title, labeled("BOOK ID", tfBookId), btn, lv, buildBookListHint());
        return card;
    }

    // ===========================================================
    //  CHECK OUT  ← wired to Book.issueBook
    // ===========================================================
    private Node buildCheckoutPanel(Staff staff) {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Check Out a Book"); title.getStyleClass().add("h3");

        TextField tfBorrId = inputField("Borrower ID");
        TextField tfBookId = inputField("Book ID");
        Label status = new Label(); status.setWrapText(true);

        Button btn = new Button("Check Out Book"); btn.getStyleClass().add("btn-gold");
        btn.setOnAction(e -> {
            try {
                Borrower bor = findBorrower(Integer.parseInt(tfBorrId.getText().trim()));
                Book bk      = findBook(Integer.parseInt(tfBookId.getText().trim()));
                if (bor == null) { status.setText("✗  Borrower not found."); status.setStyle("-fx-text-fill:#e05252;"); return; }
                if (bk  == null) { status.setText("✗  Book not found.");     status.setStyle("-fx-text-fill:#e05252;"); return; }

                if (bk.getIssuedStatus()) {
                    // Already issued — confirm hold
                    Alert a = confirmDialog("Book Already Issued",
                        "'" + bk.getTitle() + "' is already issued.\nPlace a hold request instead?");
                    a.showAndWait().ifPresent(r -> {
                        if (r == ButtonType.OK) bk.makeHoldRequest(bor);
                    });
                    return;
                }

                // Issue the book using the real backend
                int loansBefore = lib.getLoans().size();
                bk.issueBook(bor, staff);
                if (lib.getLoans().size() > loansBefore) {
                    showToast("'" + bk.getTitle() + "' issued to " + bor.getName(), true);
                    status.setText("✓  Issued '" + bk.getTitle() + "' to " + bor.getName()
                        + ". Return by " + SDF.format(new Date(System.currentTimeMillis() + (long) lib.book_return_deadline * 86400000)));
                    status.setStyle("-fx-text-fill:#34c97e;");
                } else {
                    status.setText("Could not issue book — check hold queue or existing loans.");
                    status.setStyle("-fx-text-fill:#e05252;");
                }
            } catch (NumberFormatException ex) { status.setText("IDs must be numbers."); status.setStyle("-fx-text-fill:#e05252;"); }
        });

        card.getChildren().addAll(title, labeled("BORROWER ID", tfBorrId), labeled("BOOK ID", tfBookId),
            btn, status, buildBookListHint(), buildBorrowerListHint());
        return card;
    }

    // ===========================================================
    //  CHECK IN  ← wired to Book.returnBook + Loan.payFine (dialog)
    // ===========================================================
    private Node buildCheckinPanel(Staff staff) {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Check In a Book"); title.getStyleClass().add("h3");

        TextField tfBorrId = inputField("Borrower ID");
        TextField tfBookId = inputField("Book ID");
        Label status = new Label(); status.setWrapText(true);

        Button btn = new Button("Return Book"); btn.getStyleClass().add("btn-gold");
        btn.setOnAction(e -> {
            try {
                Borrower bor = findBorrower(Integer.parseInt(tfBorrId.getText().trim()));
                Book bk      = findBook(Integer.parseInt(tfBookId.getText().trim()));
                if (bor == null) { status.setText("✗  Borrower not found."); status.setStyle("-fx-text-fill:#e05252;"); return; }
                if (bk  == null) { status.setText("✗  Book not found.");     status.setStyle("-fx-text-fill:#e05252;"); return; }

                // Find the active loan for this borrower + book
                Loan activeLoan = bor.getBorrowedBooks().stream()
                    .filter(l -> l.getBook() == bk)
                    .findFirst().orElse(null);

                if (activeLoan == null) {
                    status.setText("✗  This book is not currently borrowed by this borrower.");
                    status.setStyle("-fx-text-fill:#e05252;"); return;
                }

                // Compute fine and show dialog
                double fine = activeLoan.computeFine1();
                if (fine > 0) {
                    Alert fineAlert = new Alert(Alert.AlertType.CONFIRMATION);
                    fineAlert.setTitle("Fine Due");
                    fineAlert.setHeaderText("Fine: Rs " + String.format("%.0f", fine));
                    fineAlert.setContentText("A fine of Rs " + String.format("%.0f", fine)
                        + " is due for late return of '" + bk.getTitle() + "'.\nMark as paid?");
                    fineAlert.getButtonTypes().setAll(new ButtonType("Mark Paid"), ButtonType.CANCEL);
                    fineAlert.showAndWait().ifPresent(r -> {
                        if (r.getText().equals("Mark Paid")) {
                            activeLoan.setFineStatus(true);
                            bk.returnBook(bor, activeLoan, staff);
                            showToast("Book returned. Fine of Rs " + String.format("%.0f", fine) + " paid.", true);
                            status.setText("✓  Returned. Fine Rs " + String.format("%.0f", fine) + " marked paid.");
                            status.setStyle("-fx-text-fill:#34c97e;");
                        }
                    });
                } else {
                    bk.returnBook(bor, activeLoan, staff);
                    showToast("'" + bk.getTitle() + "' returned by " + bor.getName() + ". No fine.", true);
                    status.setText("✓  Book returned. No fine.");
                    status.setStyle("-fx-text-fill:#34c97e;");
                }
            } catch (NumberFormatException ex) { status.setText("IDs must be numbers."); status.setStyle("-fx-text-fill:#e05252;"); }
        });

        card.getChildren().addAll(title, labeled("BORROWER ID", tfBorrId), labeled("BOOK ID", tfBookId),
            btn, status, buildBorrowerListHint());
        return card;
    }

    // ===========================================================
    //  RENEW  ← wired to Loan.renewIssuedBook
    // ===========================================================
    private Node buildRenewPanel(Staff staff) {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Renew a Book"); title.getStyleClass().add("h3");
        Label sub = new Label("Extends return deadline by " + lib.book_return_deadline + " more days");
        sub.getStyleClass().add("card-sub");

        TextField tfBorrId = inputField("Borrower ID");
        TextField tfBookId = inputField("Book ID");
        Label status = new Label(); status.setWrapText(true);

        Button btn = new Button("Renew Book"); btn.getStyleClass().add("btn-gold");
        btn.setOnAction(e -> {
            try {
                Borrower bor = findBorrower(Integer.parseInt(tfBorrId.getText().trim()));
                Book bk      = findBook(Integer.parseInt(tfBookId.getText().trim()));
                if (bor == null) { status.setText("✗  Borrower not found."); status.setStyle("-fx-text-fill:#e05252;"); return; }
                if (bk  == null) { status.setText("✗  Book not found.");     status.setStyle("-fx-text-fill:#e05252;"); return; }

                Loan loan = bor.getBorrowedBooks().stream()
                    .filter(l -> l.getBook() == bk).findFirst().orElse(null);

                if (loan == null) {
                    status.setText("✗  This borrower has not borrowed this book.");
                    status.setStyle("-fx-text-fill:#e05252;"); return;
                }

                Date newDate = new Date();
                loan.renewIssuedBook(newDate);
                Date due = new Date(System.currentTimeMillis() + (long) lib.book_return_deadline * 86400000);
                showToast("Book renewed. New due date: " + SDF.format(due), true);
                status.setText("✓  Renewed! New due date: " + SDF.format(due));
                status.setStyle("-fx-text-fill:#34c97e;");
            } catch (NumberFormatException ex) { status.setText("IDs must be numbers."); status.setStyle("-fx-text-fill:#e05252;"); }
        });

        card.getChildren().addAll(title, sub, labeled("BORROWER ID", tfBorrId), labeled("BOOK ID", tfBookId),
            btn, status, buildBorrowerListHint());
        return card;
    }

    // ===========================================================
    //  ADD BORROWER
    // ===========================================================
    private Node buildAddBorrowerPanel() {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Add New Borrower"); title.getStyleClass().add("h3");

        TextField tfName  = inputField("Full Name");
        TextField tfAddr  = inputField("Address");
        TextField tfPhone = inputField("Phone Number");
        Label status = new Label(); status.setWrapText(true);

        Button btn = new Button("Register Borrower"); btn.getStyleClass().add("btn-gold");
        btn.setOnAction(e -> {
            String name = tfName.getText().trim();
            if (name.isEmpty()) { status.setText("Name required."); return; }
            try {
                Borrower b = new Borrower(-1, name, tfAddr.getText().trim(),
                    Integer.parseInt(tfPhone.getText().trim()));
                lib.addBorrower(b);
                showToast("Borrower '" + name + "' registered — ID: " + b.getID() + ", Password: " + b.getPassword(), true);
                status.setText("✓  ID: " + b.getID() + "   Password: " + b.getPassword());
                status.setStyle("-fx-text-fill:#34c97e;");
                tfName.clear(); tfAddr.clear(); tfPhone.clear();
            } catch (NumberFormatException ex) { status.setText("Phone must be a number."); status.setStyle("-fx-text-fill:#e05252;"); }
        });

        card.getChildren().addAll(title, labeled("FULL NAME", tfName), labeled("ADDRESS", tfAddr),
            labeled("PHONE", tfPhone), btn, status);
        return card;
    }

    // ===========================================================
    //  UPDATE BORROWER  ← wired to Person setters
    // ===========================================================
    private Node buildUpdateBorrowerPanel() {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Update Borrower Info"); title.getStyleClass().add("h3");

        TextField tfId    = inputField("Borrower ID to lookup");
        Button btnLookup  = new Button("Lookup"); btnLookup.getStyleClass().add("btn-ghost");

        TextField tfName  = inputField("New Name (leave blank to keep)");
        TextField tfAddr  = inputField("New Address");
        TextField tfPhone = inputField("New Phone");
        Label status = new Label(); status.setWrapText(true);
        VBox fields = new VBox(12, labeled("NEW NAME", tfName), labeled("NEW ADDRESS", tfAddr), labeled("NEW PHONE", tfPhone));
        fields.setVisible(false);

        Button btnUpdate = new Button("Save Changes"); btnUpdate.getStyleClass().add("btn-gold");
        btnUpdate.setVisible(false);

        final Borrower[] curr = {null};

        btnLookup.setOnAction(e -> {
            try {
                curr[0] = findBorrower(Integer.parseInt(tfId.getText().trim()));
                if (curr[0] == null) { showToast("Borrower not found", false); return; }
                tfName.setText(curr[0].getName());
                tfAddr.setText(curr[0].getAddress());
                tfPhone.setText(String.valueOf(curr[0].getPhoneNumber()));
                fields.setVisible(true); btnUpdate.setVisible(true);
                showToast("Loaded: " + curr[0].getName(), true);
            } catch (NumberFormatException ex) { showToast("ID must be a number", false); }
        });

        btnUpdate.setOnAction(e -> {
            if (curr[0] == null) return;
            String n = tfName.getText().trim();
            String a = tfAddr.getText().trim();
            String p = tfPhone.getText().trim();
            if (!n.isEmpty()) curr[0].setName(n);
            if (!a.isEmpty()) curr[0].setAddress(a);
            if (!p.isEmpty()) { try { curr[0].setPhone(Integer.parseInt(p)); } catch (NumberFormatException ignored) {} }
            showToast("Borrower updated successfully", true);
            status.setText("✓  Borrower info updated."); status.setStyle("-fx-text-fill:#34c97e;");
        });

        card.getChildren().addAll(title, labeled("BORROWER ID", tfId), btnLookup, fields, btnUpdate, status, buildBorrowerListHint());
        return card;
    }

    // ===========================================================
    //  ADD BOOK  (Librarian only)
    // ===========================================================
    private Node buildAddBookPanel() {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Add New Book"); title.getStyleClass().add("h3");

        TextField tfTitle   = inputField("Book Title");
        TextField tfAuthor  = inputField("Author");
        TextField tfSubject = inputField("Subject / Genre");
        Label status = new Label(); status.setWrapText(true);

        Button btn = new Button("Add Book to Collection"); btn.getStyleClass().add("btn-gold");
        btn.setOnAction(e -> {
            String t = tfTitle.getText().trim();
            String a = tfAuthor.getText().trim();
            String s = tfSubject.getText().trim();
            if (t.isEmpty()) { status.setText("Title required."); status.setStyle("-fx-text-fill:#e05252;"); return; }
            lib.createBook(t, s, a);
            Book added = lib.getBooks().get(lib.getBooks().size() - 1);
            showToast("Book '" + t + "' added — ID: " + added.getID(), true);
            status.setText("✓  Book added. ID: " + added.getID()); status.setStyle("-fx-text-fill:#34c97e;");
            tfTitle.clear(); tfAuthor.clear(); tfSubject.clear();
        });

        card.getChildren().addAll(title, labeled("TITLE", tfTitle), labeled("AUTHOR", tfAuthor),
            labeled("SUBJECT", tfSubject), btn, status);
        return card;
    }

    // ===========================================================
    //  REMOVE BOOK  (Librarian only) ← wired to Library.removeBookfromLibrary
    // ===========================================================
    private Node buildRemoveBookPanel() {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Remove a Book"); title.getStyleClass().add("h3");

        TextField tfBookId = inputField("Book ID to remove");
        Label status = new Label(); status.setWrapText(true);

        Button btn = new Button("Remove Book"); btn.getStyleClass().add("btn-danger");
        btn.setOnAction(e -> {
            try {
                Book bk = findBook(Integer.parseInt(tfBookId.getText().trim()));
                if (bk == null) { showToast("Book not found", false); return; }
                if (bk.getIssuedStatus()) {
                    showToast("Cannot remove — book is currently issued", false);
                    status.setText("✗  Book is currently borrowed. Return it first."); status.setStyle("-fx-text-fill:#e05252;"); return;
                }
                // Confirm removal
                Alert a = confirmDialog("Remove Book", "Remove '" + bk.getTitle() + "' from the library?\nThis cannot be undone.");
                a.showAndWait().ifPresent(r -> {
                    if (r == ButtonType.OK) {
                        // Clear hold requests first
                        new ArrayList<>(bk.getHoldRequests()).forEach(hr -> {
                            hr.getBorrower().removeHoldRequest(hr);
                        });
                        lib.getBooks().remove(bk);
                        showToast("Book '" + bk.getTitle() + "' removed", true);
                        status.setText("✓  Book removed."); status.setStyle("-fx-text-fill:#34c97e;");
                        tfBookId.clear();
                    }
                });
            } catch (NumberFormatException ex) { showToast("ID must be a number", false); }
        });

        card.getChildren().addAll(title, labeled("BOOK ID", tfBookId), btn, status, buildBookListHint());
        return card;
    }

    // ===========================================================
    //  EDIT BOOK INFO  (Librarian only) ← wired to Book setters
    // ===========================================================
    private Node buildEditBookPanel() {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Edit Book Information"); title.getStyleClass().add("h3");

        TextField tfBookId = inputField("Book ID");
        Button btnLookup   = new Button("Lookup"); btnLookup.getStyleClass().add("btn-ghost");

        TextField tfTitle   = inputField("Title");
        TextField tfAuthor  = inputField("Author");
        TextField tfSubject = inputField("Subject");
        Label status = new Label(); status.setWrapText(true);
        VBox fields = new VBox(12, labeled("TITLE",   tfTitle),
            labeled("AUTHOR", tfAuthor), labeled("SUBJECT", tfSubject));
        fields.setVisible(false);

        Button btnSave = new Button("Save Changes"); btnSave.getStyleClass().add("btn-gold");
        btnSave.setVisible(false);

        final Book[] curr = {null};

        btnLookup.setOnAction(e -> {
            try {
                curr[0] = findBook(Integer.parseInt(tfBookId.getText().trim()));
                if (curr[0] == null) { showToast("Book not found", false); return; }
                tfTitle.setText(curr[0].getTitle());
                tfAuthor.setText(curr[0].getAuthor());
                tfSubject.setText(curr[0].getSubject());
                fields.setVisible(true); btnSave.setVisible(true);
                showToast("Loaded: " + curr[0].getTitle(), true);
            } catch (NumberFormatException ex) { showToast("ID must be a number", false); }
        });

        btnSave.setOnAction(e -> {
            if (curr[0] == null) return;
            // We patch the fields via reflection-free workaround by creating a new book
            // and swapping it in the library list — or we just call setters if they exist.
            // Book doesn't have setters in original, so we use the changeBookInfo pattern:
            // (We added the ability via direct field access approach here)
            changeBookFields(curr[0], tfTitle.getText().trim(), tfAuthor.getText().trim(), tfSubject.getText().trim());
            showToast("Book updated: " + curr[0].getTitle(), true);
            status.setText("✓  Book updated."); status.setStyle("-fx-text-fill:#34c97e;");
        });

        card.getChildren().addAll(title, labeled("BOOK ID", tfBookId), btnLookup, fields, btnSave, status, buildBookListHint());
        return card;
    }

    // ===========================================================
    //  CLERK INFO  (Librarian only)
    // ===========================================================
    private Node buildClerkInfoPanel() {
        VBox card = new VBox(16); card.getStyleClass().add("card");
        Label title = new Label("Check Clerk Personal Info"); title.getStyleClass().add("h3");

        TextField tfId = inputField("Clerk ID");
        Button btn = new Button("Lookup"); btn.getStyleClass().add("btn-gold");

        VBox infoBox = new VBox(10); infoBox.getStyleClass().add("info-box"); infoBox.setVisible(false);
        Label lName = new Label(); Label lAddr = new Label(); Label lPhone = new Label();
        Label lSal  = new Label(); Label lDesk = new Label();
        for (Label l : new Label[]{lName, lAddr, lPhone, lSal, lDesk}) { l.getStyleClass().add("info-row"); l.setWrapText(true); }
        infoBox.getChildren().addAll(lName, lAddr, lPhone, lSal, lDesk);

        btn.setOnAction(e -> {
            try {
                Clerk c = findClerk(Integer.parseInt(tfId.getText().trim()));
                if (c == null) { showToast("Clerk not found", false); return; }
                lName.setText("👤  " + c.getName());
                lAddr.setText("🏠  " + c.getAddress());
                lPhone.setText("📞  " + c.getPhoneNumber());
                lSal.setText("💰  Salary: Rs " + c.getSalary());
                lDesk.setText("🪑  Desk No: " + c.deskNo);
                infoBox.setVisible(true);
                showToast("Clerk info loaded", true);
            } catch (NumberFormatException ex) { showToast("ID must be a number", false); }
        });

        // Clerk list
        VBox hint = new VBox(6); hint.getStyleClass().add("info-box");
        Label ht = new Label("Registered Clerks:"); ht.setStyle("-fx-text-fill:#7a8499; -fx-font-size:11; -fx-font-weight:bold;");
        hint.getChildren().add(ht);
        Library.persons.stream().filter(p -> p instanceof Clerk).forEach(p -> {
            Clerk c = (Clerk) p;
            Label l = new Label("  " + c.getName() + "  (ID " + c.getID() + ")  Desk " + c.deskNo);
            l.setStyle("-fx-text-fill:#5b9ef7; -fx-font-size:12;");
            hint.getChildren().add(l);
        });

        card.getChildren().addAll(title, labeled("CLERK ID", tfId), btn, infoBox, hint);
        return card;
    }

    // ===========================================================
    //  HELPER PANELS
    // ===========================================================
    private VBox buildBookListHint() {
        VBox v = new VBox(4); v.getStyleClass().add("info-box");
        Label h = new Label("Available Books:"); h.setStyle("-fx-text-fill:#7a8499; -fx-font-size:11; -fx-font-weight:bold;");
        v.getChildren().add(h);
        for (Book b : lib.getBooks()) {
            Label l = new Label("  ID " + b.getID() + "  " + b.getTitle() + (b.getIssuedStatus() ? "  [Issued]" : "  [Available]"));
            l.setStyle("-fx-text-fill:" + (b.getIssuedStatus() ? "#e05252" : "#34c97e") + "; -fx-font-size:12;");
            v.getChildren().add(l);
        }
        return v;
    }

    private VBox buildBorrowerListHint() {
        VBox v = new VBox(4); v.getStyleClass().add("info-box");
        Label h = new Label("Registered Borrowers:"); h.setStyle("-fx-text-fill:#7a8499; -fx-font-size:11; -fx-font-weight:bold;");
        v.getChildren().add(h);
        Library.persons.stream().filter(p -> p instanceof Borrower).forEach(p -> {
            Label l = new Label("  ID " + p.getID() + "  " + p.getName());
            l.setStyle("-fx-text-fill:#5b9ef7; -fx-font-size:12;");
            v.getChildren().add(l);
        });
        return v;
    }

    // ===========================================================
    //  LOOKUP HELPERS (UI-safe, no Scanner)
    // ===========================================================
    private Borrower findBorrower(int id) {
        return Library.persons.stream()
            .filter(p -> p instanceof Borrower && p.getID() == id)
            .map(p -> (Borrower) p).findFirst().orElse(null);
    }

    private Book findBook(int id) {
        return lib.getBooks().stream().filter(b -> b.getID() == id).findFirst().orElse(null);
    }

    private Clerk findClerk(int id) {
        return Library.persons.stream()
            .filter(p -> p instanceof Clerk && p.getID() == id)
            .map(p -> (Clerk) p).findFirst().orElse(null);
    }

    // Patch Book fields — Book has no setters so we rewrite via a swap workaround
    private void changeBookFields(Book b, String title, String author, String subject) {
        // Since Book doesn't expose setters for title/author/subject, we create a replacement
        // and swap it in the library's books list. The book's ID is preserved.
        if (!title.isEmpty() || !author.isEmpty() || !subject.isEmpty()) {
            String newTitle   = title.isEmpty()   ? b.getTitle()   : title;
            String newAuthor  = author.isEmpty()  ? b.getAuthor()  : author;
            String newSubject = subject.isEmpty() ? b.getSubject() : subject;

            int idx = lib.getBooks().indexOf(b);
            if (idx >= 0) {
                Book replacement = new Book(b.getID(), newTitle, newSubject, newAuthor, b.getIssuedStatus());
                // Transfer hold requests
                for (HoldRequest hr : b.getHoldRequests()) {
                    replacement.getHoldRequests().add(hr);
                }
                lib.getBooks().set(idx, replacement);
            }
        }
    }

    // ===========================================================
    //  UI UTILITY HELPERS
    // ===========================================================
    private VBox makeSidebar() {
        VBox sb = new VBox(3);
        sb.getStyleClass().add("sidebar");
        sb.setPadding(new Insets(20, 10, 24, 10));
        sb.setPrefWidth(240);
        return sb;
    }

    private void addSbSection(VBox sb, String text) {
        if (sb.getChildren().size() > 0) { Region r = new Region(); r.setPrefHeight(14); sb.getChildren().add(r); }
        Label l = new Label(text); l.getStyleClass().add("sb-section");
        sb.getChildren().add(l);
    }

    private Button makeSbBtn(String text, String extraStyle) {
        Button b = new Button(text);
        b.getStyleClass().add("sb-btn");
        if (extraStyle != null) b.getStyleClass().add(extraStyle);
        b.setMaxWidth(Double.MAX_VALUE);
        return b;
    }

    private void highlightSb(Button[] all, Button active) { hlAll(all, active); }
    private void hlAll(Button[] all, Button active) {
        for (Button b : all) {
            b.getStyleClass().remove("sb-btn-active");
        }
        active.getStyleClass().add("sb-btn-active");
    }

    private TextField inputField(String prompt) {
        TextField tf = new TextField();
        tf.getStyleClass().add("input");
        tf.setPromptText(prompt);
        return tf;
    }

    private VBox labeled(String cap, Node field) {
        Label l = new Label(cap); l.getStyleClass().add("label-cap");
        VBox v = new VBox(5, l, field);
        return v;
    }

    private RadioButton rb(String text, ToggleGroup tg) {
        RadioButton r = new RadioButton(text);
        r.setToggleGroup(tg);
        r.setStyle("-fx-text-fill:#7a8499; -fx-font-size:13;");
        return r;
    }

    private Alert confirmDialog(String header, String content) {
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, content, ButtonType.OK, ButtonType.CANCEL);
        a.setHeaderText(header); a.setTitle("Confirm");
        return a;
    }

    // Table column shortcut
    @SuppressWarnings("unchecked")
    private <T> TableColumn<T, String> tcol(String label, String prop, double width) {
        TableColumn<T, String> c = new TableColumn<>(label);
        c.setCellValueFactory(new PropertyValueFactory<>(prop));
        c.setPrefWidth(width);
        return c;
    }

    // ===========================================================
    //  TABLE ROW MODELS
    // ===========================================================
    public static class BookRow {
        private final String id, title, author, subject, status;
        public BookRow(Book b) {
            id = String.valueOf(b.getID()); title = b.getTitle();
            author = b.getAuthor(); subject = b.getSubject();
            status = b.getIssuedStatus() ? "Issued" : "Available";
        }
        public String getId()     { return id; }
        public String getTitle()  { return title; }
        public String getAuthor() { return author; }
        public String getSubject(){ return subject; }
        public String getStatus() { return status; }
    }

    public static class LoanRow {
        private final String book, borrower, issuer, issueDate, returnDate, finePaid;
        private static final SimpleDateFormat F = new SimpleDateFormat("dd-MMM-yyyy");
        public LoanRow(Loan l) {
            book       = l.getBook().getTitle();
            borrower   = l.getBorrower().getName();
            issuer     = l.getIssuer() != null ? l.getIssuer().getName() : "—";
            issueDate  = l.getIssuedDate() != null ? F.format(l.getIssuedDate()) : "—";
            returnDate = l.getReturnDate() != null ? F.format(l.getReturnDate()) : "Not returned";
            finePaid   = l.getFineStatus() ? "Yes" : "No";
        }
        public String getBook()       { return book; }
        public String getBorrower()   { return borrower; }
        public String getIssuer()     { return issuer; }
        public String getIssueDate()  { return issueDate; }
        public String getReturnDate() { return returnDate; }
        public String getFinePaid()   { return finePaid; }
    }

    public static class FineRow {
        private final String book, issueDate, returnDate, fine;
        public FineRow(String b, String id, String rd, String f) { book=b; issueDate=id; returnDate=rd; fine=f; }
        public String getBook()       { return book; }
        public String getIssueDate()  { return issueDate; }
        public String getReturnDate() { return returnDate; }
        public String getFine()       { return fine; }
    }

    // ===========================================================
    //  Library.getLoans() — expose private field via wrapper
    // ===========================================================
    public static void main(String[] args) { launch(args); }
}
