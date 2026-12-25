package com.android.systemui.inputdevice.tutorial.ui.composable;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.airbnb.lottie.compose.LottieAnimatableImpl;
import com.airbnb.lottie.compose.LottieAnimationState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TutorialAnimationKt$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        State state = this.f$0;
        switch (i) {
            case 0:
                ((MutableState) state).setValue(Boolean.valueOf(!((Boolean) r1.getValue()).booleanValue()));
                return Unit.INSTANCE;
            default:
                return Float.valueOf(((Number) ((LottieAnimatableImpl) ((LottieAnimationState) state)).getValue()).floatValue());
        }
    }
}
