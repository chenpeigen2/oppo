package com.android.systemui.screenrecord.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActivityStartingReceiver extends BroadcastReceiver {
    public static final Companion Companion = new Companion();
    public static final String EXTRA_INTENT = "extra_intent";
    public static final String EXTRA_OPTIONS_BUNDLE = "extra_options_bundle";
    private static final String TAG = "ActivityStartingReceiver";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Intent wrapIntent(Context context, Intent intent, Bundle bundle) {
            return new Intent(context, (Class<?>) ActivityStartingReceiver.class).putExtra(ActivityStartingReceiver.EXTRA_INTENT, intent).putExtra(ActivityStartingReceiver.EXTRA_OPTIONS_BUNDLE, bundle);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra(EXTRA_OPTIONS_BUNDLE);
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "Received event in user=" + context.getUserId() + ", action=" + intent.getAction());
        }
        context.startActivity((Intent) intent.getParcelableExtra(EXTRA_INTENT, Intent.class), bundleExtra);
    }
}
