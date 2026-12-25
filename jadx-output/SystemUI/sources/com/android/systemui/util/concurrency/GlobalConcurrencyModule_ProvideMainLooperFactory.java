package com.android.systemui.util.concurrency;

import android.os.Looper;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class GlobalConcurrencyModule_ProvideMainLooperFactory implements Factory {
    public static Looper provideMainLooper() {
        Looper looperProvideMainLooper = GlobalConcurrencyModule.provideMainLooper();
        looperProvideMainLooper.getClass();
        return looperProvideMainLooper;
    }
}
