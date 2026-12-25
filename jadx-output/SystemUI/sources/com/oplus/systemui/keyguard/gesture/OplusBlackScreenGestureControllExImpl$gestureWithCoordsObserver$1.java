package com.oplus.systemui.keyguard.gesture;

import android.os.OplusGestureMonitorManager;
import android.util.Log;
import com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBlackScreenGestureControllExImpl$gestureWithCoordsObserver$1 implements OplusGestureMonitorManager.OnGestureWithCoordsObserver {
    public /* synthetic */ OplusBlackScreenGestureControllExImpl this$0;

    public final void onDealGesture(int i, String str) {
        Log.d("OplusBlackScreenGestureControllExImpl", "gestureWithCoordsObserver::onDealGesture:" + i + ", coords = " + str);
        if (str != null) {
            this.this$0.coordinateFromObserver = str;
        }
        OplusBlackScreenGestureControllExImpl.HandlerWrapper handlerWrapper = this.this$0.getHandlerWrapper();
        OplusBlackScreenGestureControllExImpl oplusBlackScreenGestureControllExImpl = this.this$0;
        OplusBlackScreenGestureControllExImpl$gestureWithCoordsObserver$1$onDealGesture$1 oplusBlackScreenGestureControllExImpl$gestureWithCoordsObserver$1$onDealGesture$1 = new OplusBlackScreenGestureControllExImpl$gestureWithCoordsObserver$1$onDealGesture$1();
        oplusBlackScreenGestureControllExImpl$gestureWithCoordsObserver$1$onDealGesture$1.$nGestureFromObserver = i;
        oplusBlackScreenGestureControllExImpl$gestureWithCoordsObserver$1$onDealGesture$1.this$0 = oplusBlackScreenGestureControllExImpl;
        VarHandle.storeStoreFence();
        handlerWrapper.post(oplusBlackScreenGestureControllExImpl$gestureWithCoordsObserver$1$onDealGesture$1);
    }
}
