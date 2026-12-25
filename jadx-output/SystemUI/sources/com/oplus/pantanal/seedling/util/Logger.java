package com.oplus.pantanal.seedling.util;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Logger {
    private static final String DEBUG_TAG = "DEBUG_";
    private static final String HEAD_TAG = "CardWidget_";
    public static final Logger INSTANCE = new Logger();

    private Logger() {
    }

    private final String addThreadName(String str, boolean z) {
        return Bundler$$ExternalSyntheticOutline0.m(z ? Bundler$$ExternalSyntheticOutline0.m("(", Thread.currentThread().getName(), ") ") : "", str);
    }

    public static /* synthetic */ String addThreadName$default(Logger logger, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return logger.addThreadName(str, z);
    }

    private final String getSdkTag(String str) {
        return FileProvider$$ExternalSyntheticOutline0.m(HEAD_TAG, str);
    }

    public final void d(String str, String str2) {
        if (UtilsKt.sIsDebug) {
            Log.d(getSdkTag(str), addThreadName$default(this, str2, false, 2, null));
        }
    }

    public final void debug(String str, String str2, String str3) {
        d(str, CursorUtil$$ExternalSyntheticOutline0.m("[DEBUG_", str2, "]", addThreadName$default(this, str3, false, 2, null)));
    }

    public final void e(String str, String str2) {
        Log.e(getSdkTag(str), addThreadName$default(this, str2, false, 2, null));
    }

    public final void i(String str, String str2) {
        Log.d(getSdkTag(str), addThreadName$default(this, str2, false, 2, null));
    }
}
