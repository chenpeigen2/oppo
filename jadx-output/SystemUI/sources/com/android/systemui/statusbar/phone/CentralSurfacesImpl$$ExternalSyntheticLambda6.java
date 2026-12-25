package com.android.systemui.statusbar.phone;

import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.ShadeExpansionListener;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda6 implements ShadeExpansionListener {
    public /* synthetic */ CentralSurfacesImpl f$0;

    @Override // com.android.systemui.shade.ShadeExpansionListener
    public final void onPanelExpansionChanged(ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        UiEventLogger uiEventLogger = CentralSurfacesImpl.sUiEventLogger;
        float fraction = shadeExpansionChangeEvent.getFraction();
        boolean tracking = shadeExpansionChangeEvent.getTracking();
        KeyguardViewMediator keyguardViewMediator = centralSurfacesImpl.mKeyguardViewMediator;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) centralSurfacesImpl.mKeyguardStateController;
        if (keyguardStateControllerImpl.mShowing && !centralSurfacesImpl.mStatusBarKeyguardViewManager.primaryBouncerIsOrWillBeShowing() && !keyguardStateControllerImpl.mOccluded && keyguardStateControllerImpl.mCanDismissLockScreen) {
            int i = 0;
            while (true) {
                if (i < keyguardViewMediator.mLastSimStates.size()) {
                    int i2 = keyguardViewMediator.mLastSimStates.get(keyguardViewMediator.mLastSimStates.keyAt(i));
                    int i3 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                    if (i2 == 2 || i2 == 3 || i2 == 7) {
                        break;
                    } else {
                        i++;
                    }
                } else if ((!centralSurfacesImpl.mQsController.getExpanded() || !tracking) && centralSurfacesImpl.mShadeSurface.getBarState() != 2) {
                    float f = 1.0f - fraction;
                    if (f != 0.0f && (tracking || keyguardViewMediator.isAnimatingBetweenKeyguardAndSurfaceBehindOrWillBe() || centralSurfacesImpl.mKeyguardUnlockAnimationController.isUnlockingWithSmartSpaceTransition())) {
                        keyguardStateControllerImpl.notifyKeyguardDismissAmountChanged(f, tracking);
                    }
                }
            }
        }
        if (fraction == 0.0f || fraction == 1.0f) {
            if (centralSurfacesImpl.getNavigationBarView() != null) {
                centralSurfacesImpl.getNavigationBarView().updateSlippery();
            }
            if (centralSurfacesImpl.getShadeViewController() != null) {
                centralSurfacesImpl.getShadeViewController().updateSystemUiStateFlags();
            }
        }
    }
}
