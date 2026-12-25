package com.oplus.systemui.media.seedling;

import com.oplus.systemui.media.seedling.OplusSeedlingMediaDataCombineLatest;
import com.oplusos.systemui.common.feature.FeatureOption;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusSeedlingMediaDataCombineLatest$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusSeedlingMediaDataCombineLatest.Companion companion = OplusSeedlingMediaDataCombineLatest.Companion;
        return Long.valueOf(FeatureOption.isLiteLiveAlertDevice() ? 2500L : 1000L);
    }
}
