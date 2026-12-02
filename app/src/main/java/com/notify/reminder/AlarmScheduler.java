package com.notify.reminder;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.Calendar;

public class AlarmScheduler {
    static int requestCode(String id,int day){ return (id+":"+day).hashCode() & 0x7fffffff; }
    public static void scheduleAll(Context c,String json) {
        AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);
        try {
            JSONArray a=new JSONArray(json);
            for(int i=0;i<a.length();i++) {
                JSONObject r=a.getJSONObject(i); String id=r.optString("id"); String name=r.optString("name","Routine"); String time=r.optString("time","07:00"); JSONArray days=r.optJSONArray("days");
                if(days==null) continue;
                for(int d=0;d<7;d++) {
                    int req=requestCode(id,d); Intent in=new Intent(c,AlarmReceiver.class).putExtra("name",name).putExtra("id",id).putExtra("day",d);
                    PendingIntent pi=PendingIntent.getBroadcast(c,req,in,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
                    am.cancel(pi);
                    boolean enabled=false; for(int j=0;j<days.length();j++) if(days.optInt(j,-1)==d) enabled=true;
                    if(!enabled) continue;
                    String[] hm=time.split(":"); int hour=Integer.parseInt(hm[0]), minute=Integer.parseInt(hm[1]);
                    Calendar next=Calendar.getInstance(); next.set(Calendar.SECOND,0); next.set(Calendar.MILLISECOND,0); next.set(Calendar.HOUR_OF_DAY,hour); next.set(Calendar.MINUTE,minute);
                    int today=next.get(Calendar.DAY_OF_WEEK)-1; int delta=(d-today+7)%7; if(delta==0 && next.getTimeInMillis()<=System.currentTimeMillis()) delta=7; next.add(Calendar.DAY_OF_YEAR,delta);
                    if(Build.VERSION.SDK_INT>=23) am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,next.getTimeInMillis(),pi); else am.setExact(AlarmManager.RTC_WAKEUP,next.getTimeInMillis(),pi);
                }
            }
        } catch(Exception ignored) {}
    }
}
