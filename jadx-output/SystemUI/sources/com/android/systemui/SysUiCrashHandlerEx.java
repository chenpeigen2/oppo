package com.android.systemui;

import android.content.Context;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class SysUiCrashHandlerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SysUiCrashHandlerEx";
    public boolean mResetFlag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public void clear(Context context, long j) {
        Log.i(TAG, "clear");
    }

    public boolean getMResetFlag() {
        return this.mResetFlag;
    }

    public void initialize(Context context) {
        Log.i(TAG, "initialize");
    }

    public void setMResetFlag(boolean z) {
        this.mResetFlag = z;
    }
}
