package com.notify.reminder;
import android.content.*;
public class BootReceiver extends BroadcastReceiver {
 @Override public void onReceive(Context c,Intent i){ String json=c.getSharedPreferences("notify",Context.MODE_PRIVATE).getString("routines","[]"); AlarmScheduler.scheduleAll(c,json); }
}
