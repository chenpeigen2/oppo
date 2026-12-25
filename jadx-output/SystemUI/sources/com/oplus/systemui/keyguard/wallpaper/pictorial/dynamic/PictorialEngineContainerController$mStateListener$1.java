package com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic;

import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PictorialEngineContainerController$mStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ PictorialEngineContainerController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        PictorialEngineContainerController pictorialEngineContainerController = this.this$0;
        pictorialEngineContainerController.mStatusBarState = i;
        if (pictorialEngineContainerController.getMPictorialEngineContainer().isAttachedToWindow()) {
            pictorialEngineContainerController.setVisibility(pictorialEngineContainerController.mStatusBarState == 1 ? 0 : 8);
            pictorialEngineContainerController.showOrHideOplusKeyguard();
            pictorialEngineContainerController.onVisibilityChange(pictorialEngineContainerController.mStatusBarState == 1);
        }
    }
}
