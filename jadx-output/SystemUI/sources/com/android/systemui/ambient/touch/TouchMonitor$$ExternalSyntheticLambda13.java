package com.android.systemui.ambient.touch;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TouchMonitor$$ExternalSyntheticLambda13 implements Runnable {
    public /* synthetic */ TouchMonitor f$0;
    public /* synthetic */ TouchMonitor.TouchSessionImpl f$1;
    public /* synthetic */ CallbackToFutureAdapter.Completer f$2;

    @Override // java.lang.Runnable
    public final void run() {
        TouchMonitor touchMonitor = this.f$0;
        TouchMonitor.TouchSessionImpl touchSessionImpl = this.f$1;
        CallbackToFutureAdapter.Completer completer = this.f$2;
        Logger logger = touchMonitor.mLogger;
        TouchMonitor$$ExternalSyntheticLambda2 touchMonitor$$ExternalSyntheticLambda2 = new TouchMonitor$$ExternalSyntheticLambda2(2);
        TouchMonitor$$ExternalSyntheticLambda3 touchMonitor$$ExternalSyntheticLambda3 = new TouchMonitor$$ExternalSyntheticLambda3(2);
        touchMonitor$$ExternalSyntheticLambda3.f$0 = touchSessionImpl;
        VarHandle.storeStoreFence();
        logger.i(touchMonitor$$ExternalSyntheticLambda2, touchMonitor$$ExternalSyntheticLambda3);
        if (touchMonitor.mActiveTouchSessions.remove(touchSessionImpl)) {
            TouchMonitor.TouchSessionImpl.m5461$$Nest$monRemoved(touchSessionImpl);
            TouchMonitor.TouchSessionImpl predecessor = touchSessionImpl.getPredecessor();
            if (predecessor != null) {
                touchMonitor.mActiveTouchSessions.add(predecessor);
            }
            completer.set(predecessor);
        }
        if (touchMonitor.mActiveTouchSessions.isEmpty() && touchMonitor.mInitialized) {
            if (touchMonitor.mStopMonitoringPending) {
                touchMonitor.stopMonitoring(false);
            } else {
                touchMonitor.startMonitoring();
            }
        }
    }
}
