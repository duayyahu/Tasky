
package com.example.tasky; // Defines the package this class belongs to.

// Imports Android classes needed by the application.
import android.app.*;          // Provides Activity and other application components.
import android.os.*;           // Provides Android operating system classes.
import android.content.*;      // Provides classes for accessing app resources and components.
import android.graphics.Paint; // Provides tools for controlling drawing and text styles.
import android.view.*;         // Provides View and user interface interaction classes.
import android.widget.*;       // Provides UI elements such as TextView, Button, and FrameLayout.

// Imports Java utility classes.
import java.util.*;            // Provides Calendar, Date, Locale, and other utilities.
import java.text.*;            // Provides SimpleDateFormat for formatting dates.

public class MainActivity extends Activity {
    // Declares the main screen of the Tasky Android application.

    DatabaseHelper db;
    // Stores the database helper used to access the app's database.

    FrameLayout container;
    // Holds the content displayed inside the main screen's section container.

    TextView navTasks, navCalendar, navStats;
    // References the three navigation items: Tasks, Calendar, and Statistics.

    String section = "tasks", filter = "All", selectedDate;
    // section: records which screen is currently selected.
    // filter: stores the currently selected task filter.
    // selectedDate: stores the date currently selected by the user.

    Calendar month = Calendar.getInstance();
    // Creates a Calendar object initialized to the current date and time.
    // It can be used to manage the month displayed in the calendar section.

    static final int FORM_REQUEST = 10;
    // Defines a constant request code that can identify a form-related activity result.

    @Override
    public void onCreate(Bundle b) {
        // Called by Android when the Activity is first created.

        super.onCreate(b);
        // Runs the parent Activity's initialization code.

        setContentView(R.layout.activity_main);
        // Loads the activity_main.xml layout as the screen's user interface.

        db = new DatabaseHelper(this);
        // Creates a DatabaseHelper instance using this Activity's context.

        container = findViewById(R.id.sectionContainer);
        // Finds the layout that will contain the selected section's content.

        navTasks = findViewById(R.id.navTasks);
        // Connects navTasks to the Tasks navigation view in the XML layout.

        navCalendar = findViewById(R.id.navCalendar);
        // Connects navCalendar to the Calendar navigation view.

        navStats = findViewById(R.id.navStats);
        // Connects navStats to the Statistics navigation view.

        selectedDate = today();
        // Sets the initially selected date to today's date.

        ((TextView) findViewById(R.id.txtDate)).setText(
                new SimpleDateFormat(
                        "EEEE, MMMM d",
                        // EEEE = full weekday name; MMMM = full month name; d = day number.
                        Locale.getDefault()
                        // Uses the device's default locale for date formatting.
                ).format(new Date()).toUpperCase(Locale.getDefault())
                // Formats the current date and converts the result to uppercase.
        );

        navTasks.setOnClickListener(v -> showSection("tasks"));
        // Displays the Tasks section when the Tasks navigation item is clicked.

        navCalendar.setOnClickListener(v -> showSection("calendar"));
        // Displays the Calendar section when the Calendar navigation item is clicked.

        navStats.setOnClickListener(v -> showSection("stats"));
        // Displays the Statistics section when the Statistics navigation item is clicked.

        showSection("tasks");
        // Opens the Tasks section when the app starts.
    }

    int dp(float value) {
        // Converts a value measured in density-independent pixels (dp) to actual pixels.

        return (int) (
                value * getResources().getDisplayMetrics().density + 0.5f
        );
        // Multiplies the dp value by the screen density.
        // Adding 0.5f helps round the result to the nearest whole pixel.
    }

    void updateNavigationState(String selected) {
        // Updates the appearance of the navigation items based on the selected section.

        TextView[] items = {navTasks, navCalendar, navStats};
        // Stores all three navigation views in an array.

        String[] names = {"tasks", "calendar", "stats"};
        // Stores the section name corresponding to each navigation view.

        for (int i = 0; i < items.length; i++) {
            // Loops through every navigation item.

            boolean active = names[i].equals(selected);
            // Checks whether this item's section matches the selected section.

            items[i].setTextColor(
                    getColor(active ? R.color.orange_dark : R.color.muted)
            );
            // Uses orange_dark for the selected item and muted for the others.

            items[i].setTypeface(
                    null,
                    active
                            ? android.graphics.Typeface.BOLD
                            : android.graphics.Typeface.NORMAL
            );
            // Makes the selected item's text bold.
            // Keeps the other navigation items in normal font weight.

            items[i].setBackgroundResource(
                    active
                            ? R.drawable.bg_nav_selected
                            : android.R.color.transparent
            );
            // Applies the selected navigation background to the active item.
            // Gives inactive items a transparent background.
        }
    }

    void updateFilterButtons(Button[] buttons, String[] names) {
        // Updates the appearance of task filter buttons.

        for (int i = 0; i < buttons.length; i++) {
            // Loops through each filter button.

            boolean active = names[i].equals(filter);
            // Checks whether this button matches the currently selected filter.

            buttons[i].setBackgroundResource(
                    active
                            ? R.drawable.bg_filter_selected
                            : R.drawable.bg_filter_unselected
            );
            // Applies the selected background or the unselected background.

            buttons[i].setTextColor(
                    getColor(active ? android.R.color.white : R.color.navy)
            );
            // Makes selected filter text white and unselected filter text navy.
        }
    }

    String today() {
        // Returns today's date as a String.

        return new SimpleDateFormat(
                "yyyy-MM-dd",
                // yyyy = four-digit year; MM = two-digit month; dd = two-digit day.
                Locale.US
                // Uses a consistent locale so the date format remains predictable.
        ).format(new Date());
        // Gets the current date, formats it, and returns the result.
        // Example: 2026-12-01
    }

    // YOUR FRIEND CAN ADD THEIR METHODS BELOW THIS LINE.
    // Keep the new methods inside MainActivity, before its final closing brace.

}
