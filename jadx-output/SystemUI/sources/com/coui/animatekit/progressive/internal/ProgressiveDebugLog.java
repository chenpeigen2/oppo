package com.coui.animatekit.progressive.internal;

import android.util.Log;
import android.view.View;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ProgressiveDebugLog {
    public static final ProgressiveDebugLog INSTANCE = new ProgressiveDebugLog();
    public static final String TAG = "HorizontalProgAnim";

    public final void d(boolean z, String str) {
        if (z) {
            Log.d(TAG, str);
        }
    }

    public final String viewTag(View view) {
        return PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(System.identityHashCode(view), view.getClass().getSimpleName(), "#");
    }
}
