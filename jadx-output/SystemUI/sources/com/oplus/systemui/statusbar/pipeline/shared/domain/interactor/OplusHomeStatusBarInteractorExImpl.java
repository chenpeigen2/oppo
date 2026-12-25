package com.oplus.systemui.statusbar.pipeline.shared.domain.interactor;

import android.content.Context;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.OplusHomeStatusBarInteractorEx;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.systemui.common.util.ScrimUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusHomeStatusBarInteractorExImpl extends OplusHomeStatusBarInteractorEx {
    private final Context context;
    private final KeyguardStateController keyguardStateController;

    public OplusHomeStatusBarInteractorExImpl(Context context, KeyguardStateController keyguardStateController) {
        this.context = context;
        this.keyguardStateController = keyguardStateController;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.domain.interactor.OplusHomeStatusBarInteractorEx
    public final boolean shouldAnimateWhenDisableChanged() {
        if (ScrimUtil.isMiddleOrHighAnimLevel(this.context, false) && !ScrimUtil.isC3AnimLevel()) {
            return true;
        }
        KeyguardStateController keyguardStateController = this.keyguardStateController;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        if (keyguardStateControllerImpl.mOccluded) {
            return true;
        }
        return (keyguardStateControllerImpl.mShowing || keyguardStateControllerImpl.mKeyguardFadingAway || keyguardStateController.getEx().isUnlockAnimationRunning()) ? false : true;
    }
}
