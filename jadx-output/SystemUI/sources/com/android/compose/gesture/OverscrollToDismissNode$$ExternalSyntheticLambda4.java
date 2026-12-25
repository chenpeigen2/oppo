package com.android.compose.gesture;

import com.android.compose.gesture.OverscrollToDismissNode;
import com.android.mechanics.MotionValue;
import com.android.mechanics.effects.MagneticDetachKt;
import com.android.mechanics.spec.builder.MotionSpecBuilderImpl;
import com.android.mechanics.spec.builder.MotionSpecBuilderScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OverscrollToDismissNode$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OverscrollToDismissNode$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(OverscrollToDismissNode.m4950$r8$lambda$mB8udWe2jaHKfQGlFmAhnPW14((MotionValue) obj));
            default:
                OverscrollToDismissNode.Companion companion = OverscrollToDismissNode.Companion;
                MotionSpecBuilderImpl motionSpecBuilderImpl = (MotionSpecBuilderImpl) ((MotionSpecBuilderScope) obj);
                motionSpecBuilderImpl.mo5264before_X4nJt0(0.0f, MagneticDetachKt.m5188MagneticDetachSMvAFHk$default());
                motionSpecBuilderImpl.mo5260after_X4nJt0(0.0f, MagneticDetachKt.m5188MagneticDetachSMvAFHk$default());
                return Unit.INSTANCE;
        }
    }
}
