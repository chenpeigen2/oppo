package com.oplus.synergynotificationsdk.util;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LogUtil {
    private static final String ASSERT_PANIC_PROP = "persist.sys.assert.panic";
    public static final LogUtil INSTANCE = new LogUtil();
    private static final String LOGGING_STATUS_KEY = "log_switch_type";
    private static final String SUB_TAG_FORMAT = "[%s] %s";
    private static final String TAG = "OplusLog_SynergyNotificationSync_";
    private static Context appContext;
    public static volatile boolean isObserverRegistered;
    private static ContentObserver logSwitchObserver;
    public static volatile boolean oplusDebug;

    public static final void d(String str, String str2) {
        if (isLoggable(str, 3)) {
            Log.d(TAG, String.format(SUB_TAG_FORMAT, Arrays.copyOf(new Object[]{str, str2}, 2)));
        }
    }

    public static final void e(String str, String str2) {
        if (isLoggable(str, 6)) {
            Log.e(TAG, String.format(SUB_TAG_FORMAT, Arrays.copyOf(new Object[]{str, str2}, 2)));
        }
    }

    public static final boolean getSystemPropertyBoolean() {
        try {
            return ((Boolean) Class.forName("android.os.SystemProperties").getMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, ASSERT_PANIC_PROP, Boolean.FALSE)).booleanValue();
        } catch (Exception e) {
            Log.d(TAG, "getSystemPropertyBoolean e: " + e);
            return false;
        }
    }

    public static final void i(String str, String str2) {
        if (isLoggable(str, 4)) {
            Log.i(TAG, String.format(SUB_TAG_FORMAT, Arrays.copyOf(new Object[]{str, str2}, 2)));
        }
    }

    public static final boolean isLoggable(String str, int i) {
        return oplusDebug || Log.isLoggable(str, i) || i > 3;
    }

    public static final boolean isOplusDebugEnable() {
        Context context;
        boolean z = false;
        try {
            context = appContext;
        } catch (Exception e) {
            Log.d(TAG, "isOplusDebugEnable e: " + e);
        }
        if (context == null || Settings.System.getInt(context.getContentResolver(), LOGGING_STATUS_KEY, 0) == 0) {
            if (getSystemPropertyBoolean()) {
            }
            BluetoothUtils$$ExternalSyntheticOutline0.m("isOplusDebugEnable = ", TAG, z);
            return z;
        }
        z = true;
        BluetoothUtils$$ExternalSyntheticOutline0.m("isOplusDebugEnable = ", TAG, z);
        return z;
    }

    public static final void registerLogSwitchChange(Context context) {
        ContentObserver contentObserver;
        ContentResolver contentResolver;
        appContext = context.getApplicationContext();
        if (logSwitchObserver == null) {
            Log.d(TAG, "initLogSwitchObserver()");
            oplusDebug = isOplusDebugEnable();
            if (Looper.getMainLooper() != null && logSwitchObserver == null) {
                logSwitchObserver = new LogUtil$initLogSwitchObserver$1(new Handler(Looper.getMainLooper()));
            }
        }
        if (isObserverRegistered || (contentObserver = logSwitchObserver) == null) {
            return;
        }
        Context context2 = appContext;
        if (context2 != null && (contentResolver = context2.getContentResolver()) != null) {
            contentResolver.registerContentObserver(Settings.System.getUriFor(LOGGING_STATUS_KEY), true, contentObserver);
        }
        isObserverRegistered = true;
    }

    public static final void v(String str, String str2) {
        if (isLoggable(str, 2)) {
            String.format(SUB_TAG_FORMAT, Arrays.copyOf(new Object[]{str, str2}, 2));
        }
    }

    public static final void w(String str, String str2) {
        if (isLoggable(str, 5)) {
            Log.w(TAG, String.format(SUB_TAG_FORMAT, Arrays.copyOf(new Object[]{str, str2}, 2)));
        }
    }

    public static final void e(String str, String str2, Throwable th) {
        if (isLoggable(str, 6)) {
            Log.e(TAG, String.format(SUB_TAG_FORMAT, Arrays.copyOf(new Object[]{str, str2}, 2)), th);
        }
    }

    public static final void w(String str, String str2, Throwable th) {
        if (isLoggable(str, 5)) {
            Log.w(TAG, String.format(SUB_TAG_FORMAT, Arrays.copyOf(new Object[]{str, str2}, 2)), th);
        }
    }
}
