package com.oplus.systemui.keyguard.gesture;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBlackScreenGestureControllExImpl$gestureWithCoordsObserver$1$onDealGesture$1 implements Runnable {
    public /* synthetic */ int $nGestureFromObserver;
    public /* synthetic */ OplusBlackScreenGestureControllExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() throws ClassNotFoundException, NumberFormatException {
        int i = this.$nGestureFromObserver;
        boolean zHasEnableCallback = this.this$0.hasEnableCallback();
        boolean z = this.this$0.isStateNotConsume;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onDealGesture: ", i, ", hasEnableCallback: ", ", isStateNotConsume: ", zHasEnableCallback);
        sbM.append(z);
        sbM.append(", time=");
        sbM.append(jCurrentTimeMillis);
        KgdLogUtil.i("OplusBlackScreenGestureControllExImpl", sbM.toString());
        OplusBlackScreenGestureControllExImpl.access$onReceiveGesture(this.this$0, this.$nGestureFromObserver);
    }
}
