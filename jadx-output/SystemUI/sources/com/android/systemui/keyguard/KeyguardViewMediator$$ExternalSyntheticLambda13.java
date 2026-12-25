package com.android.systemui.keyguard;

import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.shared.system.QuickStepContract;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda13 implements NavigationModeController.ModeChangedListener {
    public /* synthetic */ KeyguardViewMediator f$0;

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        KeyguardViewMediator keyguardViewMediator = this.f$0;
        keyguardViewMediator.mInGestureNavigationMode = QuickStepContract.isGesturalMode(i);
        keyguardViewMediator.adjustStatusBarLocked(false, false);
    }
}
