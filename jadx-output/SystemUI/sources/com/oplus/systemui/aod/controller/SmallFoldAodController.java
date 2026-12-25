package com.oplus.systemui.aod.controller;

import android.content.Context;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.subdisplay.IAodSubFullscreenController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SmallFoldAodController extends BaseAodController {
    private IAodSubFullscreenController fullscreenController;

    public SmallFoldAodController(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.lifecycle.AodLifecycle.Observer
    public final void onDreamingCreated() {
        super.onDreamingCreated();
        if (getAodData().mAodOptionsMgr.isSubAodSwitchEnable() && getAodData().isAodFullScreenEnable()) {
            IAodSubFullscreenController subFullscreenController = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getSubFullscreenController();
            this.fullscreenController = subFullscreenController;
            if (subFullscreenController != null) {
                subFullscreenController.onCreate();
            }
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.lifecycle.AodLifecycle.Observer
    public final void onDreamingDestroyed(boolean z) {
        super.onDreamingDestroyed(z);
        IAodSubFullscreenController iAodSubFullscreenController = this.fullscreenController;
        if (iAodSubFullscreenController != null) {
            iAodSubFullscreenController.onDestroy();
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.lifecycle.AodLifecycle.Observer
    public final void onDreamingStarted(boolean z) {
        super.onDreamingStarted(z);
        IAodSubFullscreenController iAodSubFullscreenController = this.fullscreenController;
        if (iAodSubFullscreenController != null) {
            iAodSubFullscreenController.onDreamingStarted();
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.lifecycle.AodLifecycle.Observer
    public final void onDreamingStopped() {
        super.onDreamingStopped();
        IAodSubFullscreenController iAodSubFullscreenController = this.fullscreenController;
        if (iAodSubFullscreenController != null) {
            iAodSubFullscreenController.onDreamingStopped();
        }
    }
}
