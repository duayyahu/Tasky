package com.example.tasky;
import android.app.*;import android.os.*;import android.widget.*;import android.view.*;import java.util.*;
public class AddEditTaskActivity extends Activity {
    EditText title,notes; Button dateBtn,timeBtn,save,delete; Spinner priority,category; DatabaseHelper db; int taskId=-1; String date,time;
    String[] priorities={"High","Medium","Low"}, categories={"Study","Work","Personal","Shopping"};
    @Override public void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_add_edit_task);db=new DatabaseHelper(this);
        title=findViewById(R.id.inputTitle);notes=findViewById(R.id.inputNotes);dateBtn=findViewById(R.id.chooseDate);timeBtn=findViewById(R.id.chooseTime);save=findViewById(R.id.saveTask);delete=findViewById(R.id.deleteTask);priority=findViewById(R.id.spinnerPriority);category=findViewById(R.id.spinnerCategory);
        setSpinner(priority,priorities);setSpinner(category,categories);
        Calendar c=Calendar.getInstance();date=String.format(Locale.US,"%04d-%02d-%02d",c.get(Calendar.YEAR),c.get(Calendar.MONTH)+1,c.get(Calendar.DAY_OF_MONTH));time=String.format(Locale.US,"%02d:%02d",c.get(Calendar.HOUR_OF_DAY),c.get(Calendar.MINUTE));refreshDateTime();
        dateBtn.setOnClickListener(v->new DatePickerDialog(this,(view,y,m,d)->{date=String.format(Locale.US,"%04d-%02d-%02d",y,m+1,d);refreshDateTime();},c.get(Calendar.YEAR),c.get(Calendar.MONTH),c.get(Calendar.DAY_OF_MONTH)).show());
        timeBtn.setOnClickListener(v->new TimePickerDialog(this,(view,h,m)->{time=String.format(Locale.US,"%02d:%02d",h,m);refreshDateTime();},c.get(Calendar.HOUR_OF_DAY),c.get(Calendar.MINUTE),false).show());
        taskId=getIntent().getIntExtra("task_id",-1);if(taskId!=-1){for(Task t:db.getAllTasks())if(t.id==taskId){title.setText(t.title);notes.setText(t.notes);date=t.date;time=t.time;priority.setSelection(Arrays.asList(priorities).indexOf(t.priority));category.setSelection(Arrays.asList(categories).indexOf(t.category));break;}findViewById(R.id.formHeading).setContentDescription("Edit Task");save.setText("Save Changes");delete.setVisibility(View.VISIBLE);}
        delete.setOnClickListener(v->{new AlertDialog.Builder(this).setMessage("Delete this task?").setPositiveButton("Delete",(d,w)->{db.deleteTask(taskId);finish();}).setNegativeButton("Cancel",null).show();});
        save.setOnClickListener(v->{String name=title.getText().toString().trim();if(name.isEmpty()){title.setError("Please enter a title");return;}Task t=new Task(taskId,name,notes.getText().toString().trim(),date,time,priority.getSelectedItem().toString(),category.getSelectedItem().toString(),false);if(taskId==-1)db.addTask(t);else{for(Task old:db.getAllTasks())if(old.id==taskId)t.completed=old.completed;db.updateTask(t);}setResult(RESULT_OK);finish();});
    }
    void setSpinner(Spinner s,String[] data){ArrayAdapter<String>a=new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,data);a.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);s.setAdapter(a);}
    void refreshDateTime(){dateBtn.setText(date);timeBtn.setText(time);}
}
