package com.android.systemui.util.concurrency;

import android.os.Handler;
import android.os.Looper;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SysUIConcurrencyModule_ProvideIMSBgHandlerFactory implements Factory {
    public static Handler provideIMSBgHandler(Looper looper) {
        Handler handlerProvideIMSBgHandler = SysUIConcurrencyModule.INSTANCE.provideIMSBgHandler(looper);
        handlerProvideIMSBgHandler.getClass();
        return handlerProvideIMSBgHandler;
    }
}
