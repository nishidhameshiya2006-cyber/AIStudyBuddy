package com.example.aistudybuddy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/**
 * AlarmReceiver
 * BroadcastReceiver that fires when an alarm is triggered.
 * Shows a Toast notification to remind the user to study.
 */
public class AlarmReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        // Show a toast notification when alarm triggers
        Toast.makeText(
                context,
                "⏰ Study Reminder: Time to study! Don't forget your goals today.",
                Toast.LENGTH_LONG
        ).show();
    }
}
