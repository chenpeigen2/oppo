package com.android.systemui.keyguard.ui.composable;

import com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BurnInTrackerKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Function0 function0 = this.f$0;
        switch (i) {
            case 0:
                return Float.valueOf(Float.intBitsToFloat((int) (((BurnInMovementState) function0.invoke()).m6041getTranslationF1C5BW0() & 4294967295L)));
            default:
                return Float.valueOf(Float.intBitsToFloat((int) (((BurnInMovementState) function0.invoke()).m6041getTranslationF1C5BW0() >> 32)));
        }
    }
}
