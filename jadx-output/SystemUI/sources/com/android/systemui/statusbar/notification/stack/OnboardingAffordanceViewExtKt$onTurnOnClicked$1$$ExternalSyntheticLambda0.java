package com.android.systemui.statusbar.notification.stack;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OnboardingAffordanceViewExtKt$onTurnOnClicked$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OnboardingAffordanceView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OnboardingAffordanceView onboardingAffordanceView = this.f$0;
        switch (i) {
            case 0:
                onboardingAffordanceView.setOnTurnOnClickListener(null);
                break;
            default:
                onboardingAffordanceView.setOnDismissClickListener(null);
                break;
        }
        return Unit.INSTANCE;
    }
}
