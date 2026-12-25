package com.oplus.systemui.common.recovery;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class AbsRecoveryProxy {
    public final String TAG = getClass().getSimpleName();

    public abstract void doRecoveryOperation(Context context);

    public final String getTAG() {
        return this.TAG;
    }
}
