package com.android.systemui.media.controls.ui.controller;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaCarouselController$keyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ MediaCarouselController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStrongAuthStateChanged(int i) {
        MediaCarouselController mediaCarouselController = this.this$0;
        if (mediaCarouselController.keyguardUpdateMonitor.isUserInLockdown(i) || ((Boolean) ((SecureLockDeviceInteractor) mediaCarouselController.secureLockDeviceInteractor.get()).isSecureLockDeviceEnabled().getValue()).booleanValue()) {
            mediaCarouselController.debugLogger.logCarouselHidden();
            mediaCarouselController.mediaCarousel.setVisibility(8);
        } else if (mediaCarouselController.keyguardUpdateMonitor.mUserManager.isUserUnlocked(i)) {
            mediaCarouselController.debugLogger.logCarouselVisible();
            mediaCarouselController.mediaCarousel.setVisibility(0);
        }
    }
}
