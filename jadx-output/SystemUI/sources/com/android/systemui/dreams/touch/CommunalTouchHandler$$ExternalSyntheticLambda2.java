package com.android.systemui.dreams.touch;

import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.dreams.touch.CommunalTouchHandler;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalTouchHandler$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ CommunalTouchHandler f$0;
    public /* synthetic */ TouchHandler.TouchSession f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        TouchHandler.TouchSession touchSession = this.f$1;
        CommunalTouchHandler$$ExternalSyntheticLambda3 communalTouchHandler$$ExternalSyntheticLambda3 = new CommunalTouchHandler$$ExternalSyntheticLambda3();
        communalTouchHandler$$ExternalSyntheticLambda3.f$0 = (CentralSurfaces) obj;
        communalTouchHandler$$ExternalSyntheticLambda3.f$1 = touchSession;
        VarHandle.storeStoreFence();
        TouchMonitor.TouchSessionImpl touchSessionImpl = (TouchMonitor.TouchSessionImpl) touchSession;
        touchSessionImpl.mEventListeners.add(communalTouchHandler$$ExternalSyntheticLambda3);
        touchSessionImpl.registerGestureListener(new CommunalTouchHandler.AnonymousClass1());
    }
}
