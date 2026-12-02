package com.notify.reminder;
import android.app.*; import android.content.*; import android.os.Build;

public class AlarmReceiver extends BroadcastReceiver {
    static final String CHANNEL="notify_reminders";
    @Override public void onReceive(Context c,Intent i) {
        NotificationManager nm=(NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE);
        if(Build.VERSION.SDK_INT>=26) nm.createNotificationChannel(new NotificationChannel(CHANNEL,"Routine reminders",NotificationManager.IMPORTANCE_HIGH));
        String name=i.getStringExtra("name"); if(name==null) name="Your routine";
        Notification n;
        if(Build.VERSION.SDK_INT>=26) n=new Notification.Builder(c,CHANNEL).setSmallIcon(android.R.drawable.ic_lock_idle_alarm).setContentTitle("Notify reminder").setContentText(name).setAutoCancel(true).build();
        else n=new Notification.Builder(c).setSmallIcon(android.R.drawable.ic_lock_idle_alarm).setContentTitle("Notify reminder").setContentText(name).setAutoCancel(true).build();
        nm.notify((i.getStringExtra("id")+i.getIntExtra("day",0)).hashCode(),n);
        // Schedule the next weekly occurrence of this same routine.
        String json=c.getSharedPreferences("notify",Context.MODE_PRIVATE).getString("routines","[]");
        AlarmScheduler.scheduleAll(c,json);
    }
}
