package com.android.personalcontext.ace.visualizer.templates.utils;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RemoteActionUtils {
    public static final RemoteActionUtils INSTANCE = new RemoteActionUtils();
    private static final String TAG = "RemoteActionUtils";

    public final void execute(RemoteAction remoteAction, Context context, int i, Intent intent, ActivityOptions activityOptions) {
        try {
            PendingIntent actionIntent = remoteAction.getActionIntent();
            activityOptions.setPendingIntentBackgroundActivityStartMode(3);
            actionIntent.send(context, i, intent, null, null, null, activityOptions.toBundle());
        } catch (Throwable th) {
            Log.e(TAG, "Failed to execute remote action", th);
        }
    }
}
