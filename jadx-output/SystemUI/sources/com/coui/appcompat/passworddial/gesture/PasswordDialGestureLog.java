package com.coui.appcompat.passworddial.gesture;

import android.util.Log;
import com.coui.appcompat.log.COUILog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialGestureLog {
    public static final PasswordDialGestureLog INSTANCE = new PasswordDialGestureLog();
    public static final String TAG = "PasswordDialGesture";
    public static volatile boolean paramsGestureDebugEnabled;

    public static boolean isDebugEnabled() {
        return paramsGestureDebugEnabled || COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3);
    }

    public final void d(String str) {
        if (isDebugEnabled()) {
            COUILog.d(TAG, str);
        }
    }

    public final void logBlurBind(String str, String str2) {
        if (isDebugEnabled()) {
            COUILog.i(TAG, "BlurBind[" + str + "] " + str2);
        }
    }

    public final void pressScale(String str) {
        d("pressScale|" + str);
    }

    public final void reveal(String str) {
        d("reveal|" + str);
    }

    public final void w(String str) {
        if (isDebugEnabled()) {
            COUILog.w(TAG, str);
        }
    }

    public final void wBlurBind(String str, Throwable th) {
        if (th != null) {
            Log.w(TAG, str, th);
        } else {
            Log.w(TAG, str);
        }
    }
}
