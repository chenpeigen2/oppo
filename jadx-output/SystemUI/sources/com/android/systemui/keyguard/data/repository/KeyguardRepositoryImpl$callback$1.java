package com.android.systemui.keyguard.data.repository;

import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardRepositoryImpl$callback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ KeyguardRepositoryImpl this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        KeyguardRepositoryImpl keyguardRepositoryImpl = this.this$0;
        keyguardRepositoryImpl.isKeyguardShowing().setValue(Boolean.valueOf(((KeyguardStateControllerImpl) keyguardRepositoryImpl.keyguardStateController).mShowing));
        keyguardRepositoryImpl.isKeyguardOccluded().setValue(Boolean.valueOf(((KeyguardStateControllerImpl) keyguardRepositoryImpl.keyguardStateController).mOccluded));
        keyguardRepositoryImpl.isKeyguardDismissible().setValue(Boolean.valueOf(keyguardRepositoryImpl.keyguardStateController.isUnlocked()));
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onUnlockedChanged() {
        KeyguardRepositoryImpl keyguardRepositoryImpl = this.this$0;
        keyguardRepositoryImpl.getHasTrust().setValue(Boolean.valueOf(((KeyguardStateControllerImpl) keyguardRepositoryImpl.keyguardStateController).mCanDismissLockScreen));
        keyguardRepositoryImpl.isKeyguardDismissible().setValue(Boolean.valueOf(keyguardRepositoryImpl.keyguardStateController.isUnlocked()));
    }
}
