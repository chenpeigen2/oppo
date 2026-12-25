package com.android.systemui.unfold.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ScreenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ScreenTimeoutPolicyRepository f$0;
    public /* synthetic */ ScreenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScreenTimeoutPolicyRepository screenTimeoutPolicyRepository = this.f$0;
        screenTimeoutPolicyRepository.powerManager.removeScreenTimeoutPolicyListener(0, this.f$1);
        return Unit.INSTANCE;
    }
}
