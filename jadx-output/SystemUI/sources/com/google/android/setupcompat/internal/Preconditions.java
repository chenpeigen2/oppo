package com.google.android.setupcompat.internal;

import android.os.Looper;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class Preconditions {
    public static void checkArgument(String str, boolean z) {
        if (z) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m(str);
    }

    public static void checkNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ViewKt$$ExternalSyntheticBUOutline0.m(str);
    }

    public static void ensureOnMainThread(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(str.concat(" must be called from the UI thread."));
    }
}
