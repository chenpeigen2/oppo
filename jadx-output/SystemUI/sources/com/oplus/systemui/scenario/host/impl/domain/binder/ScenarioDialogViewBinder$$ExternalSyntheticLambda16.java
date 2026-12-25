package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.foundation.ScrollState;
import com.airbnb.lottie.compose.LottieAnimatableImpl;
import com.airbnb.lottie.compose.LottieAnimationState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda16 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ScenarioDialogViewBinder$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(((ScrollState) obj).getMaxValue() > 0);
            default:
                return Float.valueOf(((Number) ((LottieAnimatableImpl) ((LottieAnimationState) obj)).getValue()).floatValue());
        }
    }
}
