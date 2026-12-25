package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardQuickAffordanceInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardQuickAffordanceInteractor f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return FlowKt.asStateFlow(((KeyguardQuickAffordanceRepository) this.f$0.repository.get()).getLaunchingAffordance());
    }
}
