package com.android.mechanics.compose.modifier;

import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.builder.ComposeMotionBuilderContext;
import com.android.mechanics.spec.builder.MotionSpecBuilderKt;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final /* synthetic */ class FadeContentRevealNode$lookAheadMeasure$1$maxHeightDriven$2 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ComposeMotionBuilderContext composeMotionBuilderContext;
        FadeContentRevealNode fadeContentRevealNode = (FadeContentRevealNode) this.receiver;
        MotionDriver motionDriver = fadeContentRevealNode.motionDriver;
        if (motionDriver == null) {
            motionDriver = null;
        }
        int iOrdinal = motionDriver.getVerticalState().ordinal();
        if (iOrdinal == 0) {
            ComposeMotionBuilderContext composeMotionBuilderContext2 = fadeContentRevealNode.motionBuilderContext;
            composeMotionBuilderContext = composeMotionBuilderContext2 != null ? composeMotionBuilderContext2 : null;
            return MotionSpecBuilderKt.m5269fixedEffectsValueSpecsSCGfME(composeMotionBuilderContext, 0.0f, composeMotionBuilderContext.getEffects().m5256getDefaultXm82nJY(), CollectionsKt__CollectionsKt.emptyList());
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            ComposeMotionBuilderContext composeMotionBuilderContext3 = fadeContentRevealNode.motionBuilderContext;
            composeMotionBuilderContext = composeMotionBuilderContext3 != null ? composeMotionBuilderContext3 : null;
            return MotionSpecBuilderKt.m5269fixedEffectsValueSpecsSCGfME(composeMotionBuilderContext, 1.0f, composeMotionBuilderContext.getEffects().m5256getDefaultXm82nJY(), CollectionsKt__CollectionsKt.emptyList());
        }
        ComposeMotionBuilderContext composeMotionBuilderContext4 = fadeContentRevealNode.motionBuilderContext;
        ComposeMotionBuilderContext composeMotionBuilderContext5 = composeMotionBuilderContext4 == null ? null : composeMotionBuilderContext4;
        Mapping.Fixed zero = Mapping.Companion.getZero();
        FadeContentRevealNode$$ExternalSyntheticLambda3 fadeContentRevealNode$$ExternalSyntheticLambda3 = new FadeContentRevealNode$$ExternalSyntheticLambda3(1);
        fadeContentRevealNode$$ExternalSyntheticLambda3.f$0 = fadeContentRevealNode;
        VarHandle.storeStoreFence();
        long jM5256getDefaultXm82nJY = composeMotionBuilderContext5.getEffects().m5256getDefaultXm82nJY();
        return MotionSpecBuilderKt.m5268effectsMotionSpec4OEwqks(composeMotionBuilderContext5, zero, jM5256getDefaultXm82nJY, jM5256getDefaultXm82nJY, CollectionsKt__CollectionsKt.emptyList(), fadeContentRevealNode$$ExternalSyntheticLambda3);
    }
}
