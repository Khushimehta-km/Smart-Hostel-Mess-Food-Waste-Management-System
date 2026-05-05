package com.hostel.foodwaste.models;

import java.util.HashMap;
import java.util.Map;

/**
 * WeeklyMenu — Singleton data class holding the predefined hostel menu
 * for every day of the week.
 *
 * Structure: HashMap<Day, DayMenu>
 * DayMenu contains breakfast, lunch, snacks and dinner strings.
 */
public class WeeklyMenu {

    /** Inner class representing one day's full menu. */
    public static class DayMenu {
        private final String breakfast;
        private final String lunch;
        private final String snacks;
        private final String dinner;

        public DayMenu(String breakfast, String lunch, String snacks, String dinner) {
            this.breakfast = breakfast;
            this.lunch     = lunch;
            this.snacks    = snacks;
            this.dinner    = dinner;
        }

        public String getBreakfast() { return breakfast; }
        public String getLunch()     { return lunch;     }
        public String getSnacks()    { return snacks;    }
        public String getDinner()    { return dinner;    }
    }

    // Singleton instance
    private static final WeeklyMenu INSTANCE = new WeeklyMenu();
    public static WeeklyMenu getInstance() { return INSTANCE; }

    private final Map<String, DayMenu> menu = new HashMap<>();

    private WeeklyMenu() {
        menu.put("Monday", new DayMenu(
            "Boiled Egg, Poha (Onion, Tomato, Mini Diced Potato, Fried Peanuts & Green Peas tempered in Mustard Grain & Curry Leaves), Bread-Jam & Ketchup, Milk & Tea",
            "Punjabi Rajma Masala, Rice, Dahi Bhalla, Saunth Chutney, Salad & Fruit",
            "Chana Chaat (Kala Chana, Onion, Tomato, Diced Aloo & Cucumber), Mint Chutney, Blueberry Crush / Orange Tang",
            "Mix Veg, Dhaba Style Arhar Dal, Rice & Roti, Salad & Rice Kheer"
        ));

        menu.put("Tuesday", new DayMenu(
            "Mix Paratha, Amul Butter, Mint Chutney, Milk & Tea",
            "Aloo Gobi & Shimla Mirch, Dal Fry, Rice & Roti, Cucumber Raita, Salad & Fruit",
            "Street Style Noodles with Thin Shredded Vegetables, Ketchup, Coffee",
            "Dhaba Style Chana Masala (Thick Gravy), Moong Dal, Rice & Roti, Salad & Pastry"
        ));

        menu.put("Wednesday", new DayMenu(
            "Plain Idli & Masala Idli (Shredded Cabbage, Carrot, Capsicum & Onion tempered in Masalas), Sambar & Coconut Chutney, Milk & Tea",
            "Khatta Meetha Kaddu, Kala Chana Gravy, Rice & Poori, Boondi Raita, Salad & Fruit",
            "Macroni, Ketchup, Neembu Pani",
            "Paneer Handi (Semi Dry), Bhuna Chicken (Semi Dry), Malka Dal, Rice & Roti, Salad & Ice-Cream"
        ));

        menu.put("Thursday", new DayMenu(
            "Methi Thepla, Szechwan Chutney, Milk & Tea",
            "Khadi Pakoda, Rice, Papad, Salad & Fruit",
            "Samosa (2 Pcs), Mint Chutney, Imli Chutney, Tea",
            "Dhaba Style Dum Aloo, Dal Fry, Rice & Roti, Salad & Fruit Custard"
        ));

        menu.put("Friday", new DayMenu(
            "Vegetable Uthappam, Tomato Onion Spicy Chutney, Cornflakes, Milk & Tea",
            "Aloo Soyabean Ki Sabji, Panchratna Dal, Rice & Roti, Onion Raita, Salad & Fruit",
            "Chaat Papari (Aloo, Onion, Tomato, Dahi, Anar, Aloo Bhujia), Mint & Meethi Chutney, Rooh Aafja",
            "Home Style Matar Paneer, Egg Curry, Moong Dal, Rice & Roti, Salad & Ice-Cream"
        ));

        menu.put("Saturday", new DayMenu(
            "1st Week: Pao Bhaji (Semi-Thick Bhaji), Sides: Chopped Onion & Tomato | 2nd Week: Aloo Paratha, Dahi & Pickle, Milk & Tea",
            "Vegetable Dum Biryani, Malka Dal, Mix Raita, Salad & Fruit",
            "Dhokla, Mint Chutney, Tea",
            "Home Style Matar Aloo (Small Cubes), Yellow Dal Tadka, Rice & Roti, Salad & Gulab Jamun"
        ));

        menu.put("Sunday", new DayMenu(
            "Besan Cheela, Tomato Onion Spicy Chutney, Oats, Milk & Tea",
            "Chole, Tandoori Kulche, Rice, Sirka Pyaz Masala, Chaach, Salad & Fruit",
            "Street Style Gol Gappa, Jal Jeera",
            "Chapata Paneer, Chatpata Chicken, Malka Dal, Roti, Salad & Ice-Cream"
        ));
    }

    /**
     * Returns the DayMenu for the given day name (e.g. "Monday").
     * Returns null if the day is not found.
     */
    public DayMenu getMenuForDay(String day) {
        return menu.get(day);
    }

    /** Returns the full menu map (read-only view). */
    public Map<String, DayMenu> getAllMenus() {
        return java.util.Collections.unmodifiableMap(menu);
    }
}
