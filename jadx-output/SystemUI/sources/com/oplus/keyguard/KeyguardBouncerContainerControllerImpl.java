package com.oplus.keyguard;

import android.view.ViewGroup;
import com.android.keyguard.KeyguardBouncerContainerController;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityModel;
import com.oplus.keyguard.decorator.KeyguardBouncerScrimDecorator;
import com.oplus.systemui.notification.lockscreen.immersive.OplusImmersiveViewManager;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardBouncerContainerControllerImpl extends KeyguardBouncerContainerController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardBouncerContainerController";
    public final float bouncerExpand;
    private final KeyguardBouncerScrimDecorator bouncerScrimDecorator;
    private final Lazy immersiveViewManager;
    private final Lazy oplusLockIconViewController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public KeyguardBouncerContainerControllerImpl(ViewGroup viewGroup, Lazy lazy, Lazy lazy2) {
        super(viewGroup);
        this.oplusLockIconViewController = lazy;
        this.immersiveViewManager = lazy2;
        this.bouncerScrimDecorator = KeyguardBouncerScrimDecorator.Companion.decorate(viewGroup);
        this.bouncerExpand = -1.0f;
    }

    @Override // com.android.keyguard.KeyguardBouncerContainerController
    public void handleAbnormalAlphaWithSimMode(KeyguardSecurityContainerController keyguardSecurityContainerController) {
        if ((keyguardSecurityContainerController.getCurrentSecurityMode() == KeyguardSecurityModel.SecurityMode.SimPin || keyguardSecurityContainerController.getCurrentSecurityMode() == KeyguardSecurityModel.SecurityMode.SimPuk) && this.bouncerExpand == 0.0f) {
            keyguardSecurityContainerController.setAlpha(1.0f);
        }
    }

    @Override // com.android.keyguard.KeyguardBouncerContainerController
    public final void onBouncerVisibilityChanged(boolean z) {
        ((OplusImmersiveViewManager) this.immersiveViewManager.get()).setBouncerShowing(z);
    }
}
