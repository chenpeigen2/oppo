package com.oplus.systemui.keyguard.data.quickaffordance;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusSoundRecorderQuickAffordanceConfig$recordState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusSoundRecorderQuickAffordanceConfig f$0;
    public /* synthetic */ OplusSoundRecorderQuickAffordanceConfig$recordState$1$mAudioRecordingCallback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusSoundRecorderQuickAffordanceConfig oplusSoundRecorderQuickAffordanceConfig = this.f$0;
        oplusSoundRecorderQuickAffordanceConfig.audioManager.unregisterAudioRecordingCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
