package com.android.systemui.unfold.updates;

import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceFoldStateProvider$progressExecutor$1 implements Executor {
    public /* synthetic */ DeviceFoldStateProvider this$0;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.this$0.progressHandler.post(runnable);
    }
}
