package com.oplus.systemui.privacy;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OplusPrivacyDotViewControllerImplKt {
    public static boolean DEBUG = false;
    private static final String TAG = "OplusPrivacyDotViewController";

    public static final void access$dlog(String str) {
        if (DEBUG) {
            Log.d(TAG, str);
        }
    }
}
