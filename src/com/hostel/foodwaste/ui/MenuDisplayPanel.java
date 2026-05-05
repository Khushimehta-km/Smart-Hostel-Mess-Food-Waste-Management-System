package com.hostel.foodwaste.ui;

import com.hostel.foodwaste.models.WeeklyMenu;
import com.hostel.foodwaste.models.WeeklyMenu.DayMenu;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

/**
 * MenuDisplayPanel — Shows the hostel weekly menu for a specific day.
 *
 * <p>Usage:
 * <pre>
 *   MenuDisplayPanel panel = new MenuDisplayPanel();
 *   panel.updateMenu("Monday", Set.of("Breakfast"));   // dynamic update
 * </pre>
 *
 * <p>Call {@link #updateMenu(String, Set)} whenever the date or selected
 * meal types change to refresh the display.
 */
public class MenuDisplayPanel extends JPanel {

    // ── Constants ─────────────────────────────────────────────────────────
    private static final Color COLOR_BREAKFAST = new Color(220, 140, 30);   // Orange
    private static final Color COLOR_LUNCH     = new Color(46, 160, 67);    // Green
    private static final Color COLOR_SNACKS    = new Color(130, 80, 180);   // Purple
    private static final Color COLOR_DINNER    = new Color(50, 120, 200);   // Blue

    private static final Color HIGHLIGHT_BG    = new Color(255, 252, 220);  // Warm yellow tint
    private static final Color NORMAL_BG       = new Color(248, 250, 252);  // Near white
    private static final Color BORDER_HIGHLIGHT= new Color(220, 140, 30);   // Orange border
    private static final Color BORDER_NORMAL   = new Color(220, 225, 230);  // Light grey border

    private static final Font FONT_DAY_TITLE   = new Font("Segoe UI", Font.BOLD, 15);
    private static final Font FONT_MEAL_LABEL  = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font FONT_MEAL_TEXT   = new Font("Segoe UI", Font.PLAIN, 12);

    // Emoji icons for each meal
    private static final String ICON_BREAKFAST = "☀️ Breakfast";
    private static final String ICON_LUNCH     = "🍱 Lunch";
    private static final String ICON_SNACKS    = "🫙 Evening Snacks";
    private static final String ICON_DINNER    = "🌙 Dinner";

    // ── State ─────────────────────────────────────────────────────────────
    private final Map<String, JPanel>  mealPanels  = new LinkedHashMap<>();
    private final Map<String, JLabel>  mealLabels  = new LinkedHashMap<>();
    private final Map<String, JTextArea> mealTexts = new LinkedHashMap<>();

    private JLabel lblDayTitle;
    private JLabel lblNoMenu;
    private JPanel mealsContainer;

    // ── Constructor ───────────────────────────────────────────────────────
    public MenuDisplayPanel() {
        setLayout(new BorderLayout(0, 8));
        setBackground(Color.WHITE);
        setBorder(buildOuterBorder());

        add(buildHeader(), BorderLayout.NORTH);
        mealsContainer = buildMealsContainer();
        add(mealsContainer, BorderLayout.CENTER);

        // Default: show today's day
        java.time.LocalDate today = java.time.LocalDate.now();
        String dayName = today.getDayOfWeek()
                              .getDisplayName(java.time.format.TextStyle.FULL,
                                              java.util.Locale.ENGLISH);
        updateMenu(dayName, new HashSet<>());
    }

    // ── Public API ────────────────────────────────────────────────────────

    /**
     * Refresh the displayed menu.
     *
     * @param dayName       Full day name, e.g. "Monday"
     * @param selectedMeals Set of highlighted meal labels: "Breakfast", "Lunch", "Snacks", "Dinner"
     */
    public void updateMenu(String dayName, Set<String> selectedMeals) {
        DayMenu dayMenu = WeeklyMenu.getInstance().getMenuForDay(dayName);

        lblDayTitle.setText("  📅  " + dayName + " Menu");

        if (dayMenu == null) {
            mealsContainer.setVisible(false);
            lblNoMenu.setVisible(true);
            return;
        }

        mealsContainer.setVisible(true);
        lblNoMenu.setVisible(false);

        // Update each meal row's content and highlight state
        String[][] rows = {
            {"Breakfast", dayMenu.getBreakfast()},
            {"Lunch",     dayMenu.getLunch()},
            {"Snacks",    dayMenu.getSnacks()},
            {"Dinner",    dayMenu.getDinner()}
        };

        for (String[] row : rows) {
            String key  = row[0];
            String text = row[1];

            JPanel  panel = mealPanels.get(key);
            JTextArea ta  = mealTexts.get(key);

            if (panel == null || ta == null) continue;

            // Update text
            ta.setText(text);

            // Apply highlight if this meal is selected
            boolean highlighted = selectedMeals.contains(key);
            applyHighlight(key, panel, highlighted);
        }
    }

    // ── Build Methods ─────────────────────────────────────────────────────

    private Border buildOuterBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(34, 85, 102), 1),
            BorderFactory.createEmptyBorder(0, 0, 10, 0)
        );
    }

    /** Header strip with the day title */
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(34, 85, 102));   // primary teal
        header.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        lblDayTitle = new JLabel("  📅  Menu", JLabel.LEFT);
        lblDayTitle.setFont(FONT_DAY_TITLE);
        lblDayTitle.setForeground(Color.WHITE);
        header.add(lblDayTitle, BorderLayout.WEST);

        JLabel hint = new JLabel("Selected meals are highlighted  ★", JLabel.RIGHT);
        hint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        hint.setForeground(new Color(200, 220, 230));
        header.add(hint, BorderLayout.EAST);

        return header;
    }

    /** Container with one row per meal type */
    private JPanel buildMealsContainer() {
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBackground(Color.WHITE);
        container.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        // No-menu placeholder
        lblNoMenu = new JLabel("No menu data available for this day.", JLabel.CENTER);
        lblNoMenu.setFont(UIConstants.FONT_BODY);
        lblNoMenu.setForeground(UIConstants.TEXT_SECONDARY);
        lblNoMenu.setVisible(false);
        container.add(lblNoMenu);

        // Build rows for each meal
        buildMealRow(container, "Breakfast", ICON_BREAKFAST, COLOR_BREAKFAST);
        buildMealRow(container, "Lunch",     ICON_LUNCH,     COLOR_LUNCH);
        buildMealRow(container, "Snacks",    ICON_SNACKS,    COLOR_SNACKS);
        buildMealRow(container, "Dinner",    ICON_DINNER,    COLOR_DINNER);

        return container;
    }

    private void buildMealRow(JPanel parent, String key, String iconLabel, Color accentColor) {
        // Outer card panel
        JPanel card = new JPanel(new BorderLayout(8, 0));
        card.setBackground(NORMAL_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 4, 0, 0, accentColor),   // Left color accent
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_NORMAL, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
            )
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 999));

        // Meal label (left)
        JLabel label = new JLabel(iconLabel);
        label.setFont(FONT_MEAL_LABEL);
        label.setForeground(accentColor);
        label.setPreferredSize(new Dimension(140, 20));
        label.setVerticalAlignment(JLabel.TOP);
        card.add(label, BorderLayout.WEST);

        // Meal text (center, word-wrapped)
        JTextArea ta = new JTextArea();
        ta.setFont(FONT_MEAL_TEXT);
        ta.setForeground(UIConstants.TEXT_PRIMARY);
        ta.setWrapStyleWord(true);
        ta.setLineWrap(true);
        ta.setOpaque(false);
        ta.setEditable(false);
        ta.setFocusable(false);
        ta.setBorder(null);
        ta.setText("—");
        card.add(ta, BorderLayout.CENTER);

        // Register in maps
        mealPanels.put(key, card);
        mealLabels.put(key, label);
        mealTexts.put(key, ta);

        // Add spacing
        parent.add(Box.createVerticalStrut(5));
        parent.add(card);
    }

    private void applyHighlight(String key, JPanel card, boolean highlighted) {
        if (highlighted) {
            card.setBackground(HIGHLIGHT_BG);
            // Replace the border with the highlighted version
            Color accent = getAccentForKey(key);
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_HIGHLIGHT, 2),
                    BorderFactory.createEmptyBorder(7, 9, 7, 9)
                )
            ));
        } else {
            card.setBackground(NORMAL_BG);
            Color accent = getAccentForKey(key);
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_NORMAL, 1),
                    BorderFactory.createEmptyBorder(8, 10, 8, 10)
                )
            ));
        }
        card.repaint();
    }

    private Color getAccentForKey(String key) {
        switch (key) {
            case "Breakfast": return COLOR_BREAKFAST;
            case "Lunch":     return COLOR_LUNCH;
            case "Snacks":    return COLOR_SNACKS;
            case "Dinner":    return COLOR_DINNER;
            default:          return UIConstants.PRIMARY;
        }
    }
}
