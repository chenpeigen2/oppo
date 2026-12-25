package com.oplus.systemui.keyguard;

import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardViewMediatorExImpl$oneShotBouncerExpansionCallback$1 implements PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback {
    public /* synthetic */ OplusKeyguardViewMediatorExImpl this$0;

    @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
    public final void onExpansionChanged(float f) {
        OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl = this.this$0;
        if (((StatusBarKeyguardViewManager) oplusKeyguardViewMediatorExImpl.statusBarKeyguardViewManager.get()).primaryBouncerIsOrWillBeShowing()) {
            oplusKeyguardViewMediatorExImpl.syncOneShotClockAlphaForBouncer(f);
        }
    }

    @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
    public final void onStartingToShow() {
        OneShotAnimController oneShotAnimControllerOrNull = this.this$0.getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null) {
            oneShotAnimControllerOrNull.handleSleepOrOccluded("PrimaryBouncerShowing");
        }
    }
}
