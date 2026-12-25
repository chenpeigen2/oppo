package com.android.systemui.screenshot;

import android.app.ExitTransitionCoordinator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActionExecutor$createWindowTransition$callbacks$1 implements ExitTransitionCoordinator.ExitTransitionCallbacks {
    public /* synthetic */ ActionExecutor this$0;

    public final void hideSharedElements() {
        ActionExecutor actionExecutor = this.this$0;
        actionExecutor.isPendingSharedTransition = false;
        actionExecutor.getFinishDismiss().invoke();
    }

    public final boolean isReturnTransitionAllowed() {
        return false;
    }

    public final void onFinish() {
    }
}
