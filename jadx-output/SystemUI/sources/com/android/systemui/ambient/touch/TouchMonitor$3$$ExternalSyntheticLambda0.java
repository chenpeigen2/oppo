package com.android.systemui.ambient.touch;

import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TouchMonitor$3$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ TouchMonitor.AnonymousClass3 f$0;
    public /* synthetic */ InputEvent f$1;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        TouchMonitor.AnonymousClass3 anonymousClass3 = this.f$0;
        InputEvent inputEvent = this.f$1;
        TouchHandler touchHandler = (TouchHandler) obj;
        TouchHandler.TouchSession touchSession = (TouchHandler.TouchSession) obj2;
        if (inputEvent instanceof MotionEvent) {
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            int iRound = Math.round(motionEvent.getX());
            int iRound2 = Math.round(motionEvent.getY());
            Logger logger = anonymousClass3.this$0.mLogger;
            TouchMonitor$$ExternalSyntheticLambda2 touchMonitor$$ExternalSyntheticLambda2 = new TouchMonitor$$ExternalSyntheticLambda2(3);
            TouchMonitor$3$$ExternalSyntheticLambda5 touchMonitor$3$$ExternalSyntheticLambda5 = new TouchMonitor$3$$ExternalSyntheticLambda5();
            touchMonitor$3$$ExternalSyntheticLambda5.f$0 = touchHandler;
            touchMonitor$3$$ExternalSyntheticLambda5.f$1 = iRound;
            touchMonitor$3$$ExternalSyntheticLambda5.f$2 = iRound2;
            touchMonitor$3$$ExternalSyntheticLambda5.f$3 = touchSession;
            VarHandle.storeStoreFence();
            logger.i(touchMonitor$$ExternalSyntheticLambda2, touchMonitor$3$$ExternalSyntheticLambda5);
        }
        touchHandler.onSessionStart(touchSession);
    }
}
