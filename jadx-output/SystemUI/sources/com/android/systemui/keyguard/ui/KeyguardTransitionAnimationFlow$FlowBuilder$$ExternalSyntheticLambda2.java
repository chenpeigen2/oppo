package com.android.systemui.keyguard.ui;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Ref$BooleanRef f$1;

    public /* synthetic */ KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fFloatValue;
        switch (this.$r8$classId) {
            case 0:
                fFloatValue = ((Number) this.f$0.invoke(Boolean.valueOf(this.f$1.element))).floatValue();
                break;
            default:
                fFloatValue = ((Number) this.f$0.invoke(Boolean.valueOf(this.f$1.element))).floatValue();
                break;
        }
        return Float.valueOf(fFloatValue);
    }
}
