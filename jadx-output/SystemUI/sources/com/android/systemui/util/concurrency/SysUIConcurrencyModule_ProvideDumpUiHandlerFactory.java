package com.android.systemui.util.concurrency;

import android.os.Handler;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class SysUIConcurrencyModule_ProvideDumpUiHandlerFactory implements Factory {
    public static Handler provideDumpUiHandler() {
        Handler handlerProvideDumpUiHandler = SysUIConcurrencyModule.INSTANCE.provideDumpUiHandler();
        handlerProvideDumpUiHandler.getClass();
        return handlerProvideDumpUiHandler;
    }
}
