package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrimaryBouncerToGoneTransitionViewModel f$0;
    public /* synthetic */ Function0 f$1;

    public /* synthetic */ PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.willRunDismissFromKeyguard = ((Boolean) ((PrimaryBouncerToGoneTransitionViewModel$bouncerAlpha$2) this.f$1).invoke()).booleanValue();
                return Unit.INSTANCE;
            default:
                return PrimaryBouncerToGoneTransitionViewModel.$r8$lambda$_9zi3DF5Fu8Sdr_5jSbv9RqJU6A(this.f$0, this.f$1);
        }
    }
}
