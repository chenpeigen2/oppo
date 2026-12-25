package com.oplus.systemui.keyguard.gesture;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBlackScreenGestureDoubleTapController$adjustDoubleClickEnabled$1 implements Runnable {
    public /* synthetic */ int $userId;
    public /* synthetic */ OplusBlackScreenGestureDoubleTapController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsSupportNewDoubleTap = BlackScreenGestureUtil.isSupportNewDoubleTap(this.this$0.context);
        OplusBlackScreenGestureDoubleTapController oplusBlackScreenGestureDoubleTapController = this.this$0;
        boolean zAccess$isDoubleClickNewSwitchOn = zIsSupportNewDoubleTap ? OplusBlackScreenGestureDoubleTapController.access$isDoubleClickNewSwitchOn(oplusBlackScreenGestureDoubleTapController) : OplusBlackScreenGestureDoubleTapController.access$isGestureSwitchOn(oplusBlackScreenGestureDoubleTapController) && OplusBlackScreenGestureDoubleTapController.access$isDoubleClickSwitchOn(this.this$0);
        boolean z = zAccess$isDoubleClickNewSwitchOn != this.this$0.isSupportDoubleClick;
        this.this$0.isSupportDoubleClick = zAccess$isDoubleClickNewSwitchOn;
        if (z) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll().onEnableChanged(false);
        }
        KgdLogUtil.i("OplusBlackScreenGestureDoubleTapController", "adjustDoubleClickEnabled, userId = " + this.$userId + ", isSupportDoubleClick = " + this.this$0.isSupportDoubleClick);
    }
}
