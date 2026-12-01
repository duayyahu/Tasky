package com.example.tasky;
import android.app.*;import android.os.*;import android.content.*;import android.graphics.Paint;import android.view.*;import android.widget.*;import java.util.*;import java.text.*;
public class MainActivity extends Activity {
    DatabaseHelper db; FrameLayout container; TextView navTasks,navCalendar,navStats; String section="tasks",filter="All",selectedDate; Calendar month=Calendar.getInstance(); static final int FORM_REQUEST=10;
    @Override public void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_main);db=new DatabaseHelper(this);container=findViewById(R.id.sectionContainer);navTasks=findViewById(R.id.navTasks);navCalendar=findViewById(R.id.navCalendar);navStats=findViewById(R.id.navStats);
        selectedDate=today();((TextView)findViewById(R.id.txtDate)).setText(new SimpleDateFormat("EEEE, MMMM d",Locale.getDefault()).format(new Date()).toUpperCase(Locale.getDefault()));
        navTasks.setOnClickListener(v->showSection("tasks"));navCalendar.setOnClickListener(v->showSection("calendar"));navStats.setOnClickListener(v->showSection("stats"));showSection("tasks");}
    int dp(float value){return (int)(value*getResources().getDisplayMetrics().density+0.5f);}
    void updateNavigationState(String selected){
        TextView[] items={navTasks,navCalendar,navStats};String[] names={"tasks","calendar","stats"};
        for(int i=0;i<items.length;i++){boolean active=names[i].equals(selected);items[i].setTextColor(getColor(active?R.color.orange_dark:R.color.muted));items[i].setTypeface(null,active?android.graphics.Typeface.BOLD:android.graphics.Typeface.NORMAL);items[i].setBackgroundResource(active?R.drawable.bg_nav_selected:android.R.color.transparent);}
    }
    void updateFilterButtons(Button[] buttons,String[] names){
        for(int i=0;i<buttons.length;i++){boolean active=names[i].equals(filter);buttons[i].setBackgroundResource(active?R.drawable.bg_filter_selected:R.drawable.bg_filter_unselected);buttons[i].setTextColor(getColor(active?android.R.color.white:R.color.navy));}
    }
    String today(){return new SimpleDateFormat("yyyy-MM-dd",Locale.US).format(new Date());}