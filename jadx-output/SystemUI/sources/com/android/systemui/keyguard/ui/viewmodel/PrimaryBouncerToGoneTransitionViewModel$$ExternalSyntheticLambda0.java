package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrimaryBouncerToGoneTransitionViewModel f$0;

    public /* synthetic */ PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel = this.f$0;
        Float f = (Float) obj;
        switch (i) {
            case 0:
                f.getClass();
                return (primaryBouncerToGoneTransitionViewModel.willRunDismissFromKeyguard || primaryBouncerToGoneTransitionViewModel.leaveShadeOpen) ? Float.valueOf(1.0f) : Float.valueOf(0.0f);
            case 1:
                return PrimaryBouncerToGoneTransitionViewModel.$r8$lambda$1FTOgvGTqFfGHoPQXOJps1a0QLg(primaryBouncerToGoneTransitionViewModel, f.floatValue());
            default:
                return primaryBouncerToGoneTransitionViewModel.willRunDismissFromKeyguard ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
        }
    }
}
