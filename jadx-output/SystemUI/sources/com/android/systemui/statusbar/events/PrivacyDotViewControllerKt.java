package com.android.systemui.statusbar.events;

import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class PrivacyDotViewControllerKt {
    private static final String TAG = "PrivacyDotViewController";
    public static boolean debug;

    public static final void access$dlog(String str) {
        if (debug) {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, str, null, 8);
        }
    }
}
