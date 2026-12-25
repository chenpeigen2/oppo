package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.policy.KeyguardStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardBypassController$faceAuthEnabledChangedCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ KeyguardBypassController this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onFaceEnrolledChanged() {
        KeyguardBypassController.access$notifyListeners(this.this$0);
    }
}
