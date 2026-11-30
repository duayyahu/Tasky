package com.example.tasky;
import android.app.*;import android.os.*;import android.widget.*;import android.view.*;import java.util.*;

    void setSpinner(Spinner s,String[] data){ArrayAdapter<String>a=new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,data);a.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);s.setAdapter(a);}
    void refreshDateTime(){dateBtn.setText(date);timeBtn.setText(time);}
}
