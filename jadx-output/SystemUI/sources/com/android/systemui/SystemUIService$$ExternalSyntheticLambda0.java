package com.android.systemui;

import java.io.IOException;
import java.lang.Thread;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SystemUIService$$ExternalSyntheticLambda0 implements Thread.UncaughtExceptionHandler {
    public /* synthetic */ SystemUIService f$0;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) throws IOException {
        this.f$0.mLogBufferEulogizer.record(th);
    }
}
