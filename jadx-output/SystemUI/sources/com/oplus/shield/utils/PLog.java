package com.oplus.shield.utils;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.SystemProperties;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class PLog {
    public static boolean mIsDebug;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LoggerObserver extends ContentObserver {
        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            PLog.mIsDebug = SystemProperties.getBoolean("persist.sys.assert.panic", false);
        }
    }

    public static void d(String str) {
        if (mIsDebug) {
            Log.d("AppPlatform.Shield", str);
        }
    }

    public static void e(String str) {
        Log.e("AppPlatform.Shield", str);
    }

    public static void setDebug(boolean z) {
        mIsDebug = z;
    }
}
