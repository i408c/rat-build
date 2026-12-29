package com.example.rat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent i) {
        String url = c.getSharedPreferences("rat", Context.MODE_PRIVATE)
            .getString("server", "");
        if (url.isEmpty()) return;
        Intent svc = new Intent(c, ControlService.class);
        if (Build.VERSION.SDK_INT >= 26) c.startForegroundService(svc);
        else c.startService(svc);
    }
}
