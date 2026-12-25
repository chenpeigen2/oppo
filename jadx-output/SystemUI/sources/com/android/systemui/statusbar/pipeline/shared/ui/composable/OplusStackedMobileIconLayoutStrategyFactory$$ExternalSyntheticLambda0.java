package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusProductType;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusStackedMobileIconLayoutStrategyFactory$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusStackedMobileIconLayoutStrategyFactory f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusProductType oplusProductType;
        int i = 0;
        while (true) {
            if (i >= 2) {
                oplusProductType = (CustomizeFeatureOption.sIsShowBig5G || CustomizeFeatureOption.sIsShowBig5GUWC) ? OplusProductType.BigType.INSTANCE : OplusProductType.Default.INSTANCE;
            } else {
                if (CustomizeFeatureOption.sIsTigo5GIconSupport[i]) {
                    oplusProductType = OplusProductType.TigoFiveG.INSTANCE;
                    break;
                }
                i++;
            }
        }
        if (oplusProductType instanceof OplusProductType.Default) {
            return DefaultStackedMobileIconLayoutStrategy.INSTANCE;
        }
        if (oplusProductType instanceof OplusProductType.TigoFiveG) {
            return TigoFiveGStackedMobileIconLayoutStrategy.INSTANCE;
        }
        if (oplusProductType instanceof OplusProductType.BigType) {
            return BigTypeStackedMobileIconLayoutStrategy.INSTANCE;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
