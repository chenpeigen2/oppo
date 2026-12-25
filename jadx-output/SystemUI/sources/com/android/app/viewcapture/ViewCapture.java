package com.android.app.viewcapture;

import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ViewCapture {
    public static final LooperExecutor MAIN_EXECUTOR;

    static {
        Looper mainLooper = Looper.getMainLooper();
        LooperExecutor looperExecutor = new LooperExecutor();
        looperExecutor.mHandler = new Handler(mainLooper);
        VarHandle.storeStoreFence();
        MAIN_EXECUTOR = looperExecutor;
    }
}
