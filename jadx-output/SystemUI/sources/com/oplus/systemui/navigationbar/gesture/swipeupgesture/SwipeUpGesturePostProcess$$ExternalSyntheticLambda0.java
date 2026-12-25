package com.oplus.systemui.navigationbar.gesture.swipeupgesture;

import com.oplus.systemui.navigationbar.observer.NavStateObserver;
import com.oplus.systemui.navigationbar.observer.SwipeUpGestureMistouchPreventionObserver;
import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SwipeUpGesturePostProcess$$ExternalSyntheticLambda0 implements IObserverListener {
    public /* synthetic */ SwipeUpGesturePostProcess f$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        SwipeUpGesturePostProcess swipeUpGesturePostProcess = this.f$0;
        swipeUpGesturePostProcess.mMistouchEnable = false;
        if (NavStateObserver.INSTANCE.getNavState() == 2 && SwipeUpGestureMistouchPreventionObserver.INSTANCE.getSwipeUpGestureMistouchPrevention() == 1) {
            swipeUpGesturePostProcess.mMistouchEnable = true;
        }
        swipeUpGesturePostProcess.mHasSwipeOnceInMisTouch = false;
    }
}
