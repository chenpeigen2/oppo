package com.android.systemui.statusbar.phone;

import android.util.Log;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DelegateTransitionAnimatorController;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LegacyActivityStarterInternalImpl$wrapAnimationControllerForLockscreen$1$1 extends DelegateTransitionAnimatorController {
    public final /* synthetic */ boolean $dismissShade;
    public final /* synthetic */ LegacyActivityStarterInternalImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyActivityStarterInternalImpl$wrapAnimationControllerForLockscreen$1$1(ActivityTransitionAnimator.Controller controller, LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl, boolean z) {
        super(controller);
        this.this$0 = legacyActivityStarterInternalImpl;
        this.$dismissShade = z;
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onIntentStarted(boolean z) {
        CentralSurfaces centralSurfaces;
        getDelegate().onIntentStarted(z);
        if (!z || (centralSurfaces = this.this$0.getCentralSurfaces()) == null) {
            return;
        }
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) centralSurfaces;
        centralSurfacesImpl.mIsLaunchingActivityOverLockscreen = true;
        centralSurfacesImpl.mDismissingShadeForActivityLaunch = this.$dismissShade;
        centralSurfacesImpl.mKeyguardViewMediator.mKeyguardTransitions.setLaunchingActivityOverLockscreen(true);
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onTransitionAnimationCancelled(Boolean bool) {
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl = this.this$0;
        if (bool != null) {
            ((KeyguardViewMediator) legacyActivityStarterInternalImpl.keyguardViewMediatorLazy.get()).setOccluded(bool.booleanValue());
        }
        CentralSurfaces centralSurfaces = legacyActivityStarterInternalImpl.getCentralSurfaces();
        if (centralSurfaces != null) {
            CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) centralSurfaces;
            centralSurfacesImpl.mIsLaunchingActivityOverLockscreen = false;
            centralSurfacesImpl.mDismissingShadeForActivityLaunch = false;
            centralSurfacesImpl.mKeyguardViewMediator.mKeyguardTransitions.setLaunchingActivityOverLockscreen(false);
        }
        getDelegate().onTransitionAnimationCancelled(bool);
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        CentralSurfaces centralSurfaces = this.this$0.getCentralSurfaces();
        if (centralSurfaces != null) {
            CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) centralSurfaces;
            centralSurfacesImpl.mIsLaunchingActivityOverLockscreen = false;
            centralSurfacesImpl.mDismissingShadeForActivityLaunch = false;
            centralSurfacesImpl.mKeyguardViewMediator.mKeyguardTransitions.setLaunchingActivityOverLockscreen(false);
        }
        getDelegate().onTransitionAnimationEnd(z);
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        super.onTransitionAnimationStart(z);
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl = this.this$0;
        if (!((KeyguardStateControllerImpl) legacyActivityStarterInternalImpl.keyguardStateController).mShowing || ((KeyguardStateControllerImpl) legacyActivityStarterInternalImpl.keyguardStateController).mKeyguardGoingAway) {
            return;
        }
        Log.d("LegacyActivityStarterInternalImpl", "Setting occluded = true in #startActivity.");
        ((KeyguardViewMediator) legacyActivityStarterInternalImpl.keyguardViewMediatorLazy.get()).setOccluded(true);
    }
}
