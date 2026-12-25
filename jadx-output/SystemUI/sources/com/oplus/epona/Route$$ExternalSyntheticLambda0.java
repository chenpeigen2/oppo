package com.oplus.epona;

import java.util.concurrent.ThreadFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class Route$$ExternalSyntheticLambda0 implements ThreadFactory {
    public /* synthetic */ String f$0;
    public /* synthetic */ Boolean f$1;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f$0;
        Boolean bool = this.f$1;
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(bool.booleanValue());
        return thread;
    }
}
