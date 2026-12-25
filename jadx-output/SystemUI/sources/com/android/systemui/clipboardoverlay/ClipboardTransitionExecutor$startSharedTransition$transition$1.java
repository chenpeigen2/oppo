package com.android.systemui.clipboardoverlay;

import android.app.ExitTransitionCoordinator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ClipboardTransitionExecutor$startSharedTransition$transition$1 implements ExitTransitionCoordinator.ExitTransitionCallbacks {
    public /* synthetic */ Runnable $onReady;

    public final void hideSharedElements() {
        this.$onReady.run();
    }

    public final boolean isReturnTransitionAllowed() {
        return false;
    }

    public final void onFinish() {
    }
}
