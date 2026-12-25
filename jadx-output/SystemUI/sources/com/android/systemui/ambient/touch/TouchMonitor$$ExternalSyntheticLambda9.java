package com.android.systemui.ambient.touch;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.ambient.touch.TouchMonitor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TouchMonitor$$ExternalSyntheticLambda9 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ TouchMonitor f$0;
    public /* synthetic */ TouchMonitor.TouchSessionImpl f$1;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        TouchMonitor touchMonitor = this.f$0;
        TouchMonitor.TouchSessionImpl touchSessionImpl = this.f$1;
        Executor executor = touchMonitor.mMainExecutor;
        TouchMonitor$$ExternalSyntheticLambda13 touchMonitor$$ExternalSyntheticLambda13 = new TouchMonitor$$ExternalSyntheticLambda13();
        touchMonitor$$ExternalSyntheticLambda13.f$0 = touchMonitor;
        touchMonitor$$ExternalSyntheticLambda13.f$1 = touchSessionImpl;
        touchMonitor$$ExternalSyntheticLambda13.f$2 = completer;
        VarHandle.storeStoreFence();
        executor.execute(touchMonitor$$ExternalSyntheticLambda13);
        return "DreamOverlayTouchMonitor::pop";
    }
}
