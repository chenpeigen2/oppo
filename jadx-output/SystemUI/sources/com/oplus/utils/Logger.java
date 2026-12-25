package com.oplus.utils;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.SystemProperties;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Logger {
    public static boolean sDEBUG = getDebugMode();
    public static final AtomicBoolean sInitialized = new AtomicBoolean(false);
    public static volatile Logger sInstance;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LoggerObserver extends ContentObserver {
        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            Logger.sDEBUG = Logger.getDebugMode();
        }
    }

    public static void d(String str, String str2, Object... objArr) {
        if (sDEBUG) {
            if (objArr.length > 0) {
                str2 = String.format(str2, objArr);
            }
            Log.d(str, str2);
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        if (sDEBUG) {
            if (objArr.length > 0) {
                str2 = String.format(str2, objArr);
            }
            Log.e(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean getDebugMode() {
        return SystemProperties.getBoolean("persist.sys.assert.panic", false);
    }

    public static Logger getInstance() {
        if (sInstance == null) {
            synchronized (Logger.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new Logger();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public static void setDebug(boolean z) {
        sDEBUG = z;
    }
}
