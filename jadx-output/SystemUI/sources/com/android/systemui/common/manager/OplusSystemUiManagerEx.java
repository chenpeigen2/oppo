package com.android.systemui.common.manager;

import android.content.Context;
import android.os.IBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusSystemUiManagerEx {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusSystemUiManagerEx";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public IBinder getBinder() {
        return null;
    }

    public Context getContext() {
        return null;
    }

    public abstract void initComponentAfterStartingServices();

    public abstract void initComponentBeforeStartingServices();

    public abstract boolean isCalledPreviewStatusFalse();

    public abstract void onCommonComponentInit();
}
