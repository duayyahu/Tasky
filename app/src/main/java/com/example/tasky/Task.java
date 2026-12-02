/* This App Developed By Dua Shaban Mohammed */
package com.example.tasky;
public class Task {
    public int id; public String title, notes, date, time, priority, category; public boolean completed;
    public Task(int id,String title,String notes,String date,String time,String priority,String category,boolean completed){
        this.id=id; this.title=title; this.notes=notes; this.date=date; this.time=time; this.priority=priority; this.category=category; this.completed=completed;
    }
}
