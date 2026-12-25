package com.android.systemui.screenshot;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.ImageExporter;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ImageExporter$$ExternalSyntheticLambda0 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ Executor f$0;
    public /* synthetic */ ImageExporter.Task f$1;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        Executor executor = this.f$0;
        ImageExporter.Task task = this.f$1;
        Duration duration = ImageExporter.PENDING_ENTRY_TTL;
        ImageExporter$$ExternalSyntheticLambda1 imageExporter$$ExternalSyntheticLambda1 = new ImageExporter$$ExternalSyntheticLambda1();
        imageExporter$$ExternalSyntheticLambda1.f$0 = completer;
        imageExporter$$ExternalSyntheticLambda1.f$1 = task;
        VarHandle.storeStoreFence();
        executor.execute(imageExporter$$ExternalSyntheticLambda1);
        return task;
    }
}
