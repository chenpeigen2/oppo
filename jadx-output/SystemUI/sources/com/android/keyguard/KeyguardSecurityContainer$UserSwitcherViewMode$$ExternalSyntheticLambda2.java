package com.android.keyguard;

import com.android.keyguard.KeyguardSecurityContainer;
import com.android.systemui.statusbar.policy.UserSwitcherController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2 implements UserSwitcherController.UserSwitchCallback {
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode f$0;

    @Override // com.android.systemui.statusbar.policy.UserSwitcherController.UserSwitchCallback
    public final void onUserSwitched() {
        this.f$0.setupUserSwitcher();
    }
}
