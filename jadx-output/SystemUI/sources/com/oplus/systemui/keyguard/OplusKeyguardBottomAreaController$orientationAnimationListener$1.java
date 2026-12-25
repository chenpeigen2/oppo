package com.oplus.systemui.keyguard;

import android.util.Log;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.systemui.common.manager.OplusKeyguardOrientationManager;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardBottomAreaController$orientationAnimationListener$1 implements OplusKeyguardOrientationManager.OrientationAnimationListener {
    public /* synthetic */ OplusKeyguardBottomAreaController this$0;

    @Override // com.oplus.systemui.common.manager.OplusKeyguardOrientationManager.OrientationAnimationListener
    public final void onAppearAnimationCancel() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardBottomAreaController-->onAppearAnimationCancel");
        }
        OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel = this.this$0.viewModel;
        if (oplusKeyguardBottomAreaViewModel != null) {
            oplusKeyguardBottomAreaViewModel.updateOrientationAlpha(1.0f);
        }
    }

    @Override // com.oplus.systemui.common.manager.OplusKeyguardOrientationManager.OrientationAnimationListener
    public final void onAppearAnimationEnd() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardBottomAreaController-->onAppearAnimationEnd");
        }
        OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel = this.this$0.viewModel;
        if (oplusKeyguardBottomAreaViewModel != null) {
            oplusKeyguardBottomAreaViewModel.updateOrientationAlpha(1.0f);
        }
    }

    @Override // com.oplus.systemui.common.manager.OplusKeyguardOrientationManager.OrientationAnimationListener
    public final void onAppearAnimationProgress(float f) {
        OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel = this.this$0.viewModel;
        if (oplusKeyguardBottomAreaViewModel != null) {
            oplusKeyguardBottomAreaViewModel.updateOrientationAlpha(f);
        }
    }

    @Override // com.oplus.systemui.common.manager.OplusKeyguardOrientationManager.OrientationAnimationListener
    public final void onOrientationChangedStart(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "onOrientationChangedStart newRotation = ", "OplusKeyguardBottomAreaController-->", "SystemUi--Keyguard");
        }
        OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel = this.this$0.viewModel;
        if (oplusKeyguardBottomAreaViewModel != null) {
            oplusKeyguardBottomAreaViewModel.updateOrientationAlpha(0.0f);
        }
    }
}
