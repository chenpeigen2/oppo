package com.oplus.systemui.keyguard;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.oplus.systemui.keyguard.watcher.PictorialStateWatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardBottomAreaController$pictorialStateWatcher$1 implements PictorialStateWatcher.Observer {
    public /* synthetic */ OplusKeyguardBottomAreaController this$0;

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialPreloadViewLoad(boolean z) {
        OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.this$0;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onPictorialPreloadViewLoad ", OplusKeyguardBottomAreaControllerEx.TAG, z);
        if (!z || oplusKeyguardBottomAreaController.mIsLaunchTransitionRunning) {
            return;
        }
        oplusKeyguardBottomAreaController.resetStart();
    }
}
