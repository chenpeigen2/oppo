package com.android.systemui.util.concurrency;

import android.os.Looper;
import dagger.internal.Factory;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SysUIConcurrencyModule_ProvideIMSBgExecutorFactory implements Factory {
    public static Executor provideIMSBgExecutor(Looper looper) {
        Executor executorProvideIMSBgExecutor = SysUIConcurrencyModule.INSTANCE.provideIMSBgExecutor(looper);
        executorProvideIMSBgExecutor.getClass();
        return executorProvideIMSBgExecutor;
    }
}
