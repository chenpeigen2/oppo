package com.oplus.systemui.keyguard.gesture;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusBlackScreenGestureControllExImpl$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OplusBlackScreenGestureControllExImpl this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        OplusBlackScreenGestureControllExImpl oplusBlackScreenGestureControllExImpl = this.this$0;
        OplusBlackScreenGestureControllExImpl.HandlerWrapper handlerWrapper = oplusBlackScreenGestureControllExImpl.getHandlerWrapper();
        OplusBlackScreenGestureControllExImpl.AnonymousClass1 anonymousClass1 = new OplusBlackScreenGestureControllExImpl.AnonymousClass1(8);
        anonymousClass1.this$0 = oplusBlackScreenGestureControllExImpl;
        VarHandle.storeStoreFence();
        handlerWrapper.post(anonymousClass1);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        OplusBlackScreenGestureControllExImpl oplusBlackScreenGestureControllExImpl = this.this$0;
        OplusBlackScreenGestureControllExImpl.HandlerWrapper handlerWrapper = oplusBlackScreenGestureControllExImpl.getHandlerWrapper();
        OplusBlackScreenGestureControllExImpl.AnonymousClass1 anonymousClass1 = new OplusBlackScreenGestureControllExImpl.AnonymousClass1(9);
        anonymousClass1.this$0 = oplusBlackScreenGestureControllExImpl;
        VarHandle.storeStoreFence();
        handlerWrapper.post(anonymousClass1);
    }
}
