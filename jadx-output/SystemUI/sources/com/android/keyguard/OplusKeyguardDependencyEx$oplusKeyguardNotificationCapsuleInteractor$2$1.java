package com.android.keyguard;

import com.android.systemui.keyguard.KeyguardNotificationCapsuleInteractorEx;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1 implements KeyguardNotificationCapsuleInteractorEx {
    @Override // com.android.systemui.keyguard.KeyguardNotificationCapsuleInteractorEx
    public Flow getNotificationCapsuleViewVisibility() {
        return FlowKt.emptyFlow();
    }

    @Override // com.android.systemui.keyguard.KeyguardNotificationCapsuleInteractorEx
    public /* bridge */ /* synthetic */ void setNotificationCapsuleViewVisibility(int i) {
        super.setNotificationCapsuleViewVisibility(i);
    }
}
