package com.android.systemui.communal.ui.compose.section;

import com.android.systemui.communal.ui.compose.section.HubOnboardingSection;
import com.android.systemui.communal.ui.viewmodel.HubOnboardingViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HubOnboardingSection$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ HubOnboardingSection$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ((HubOnboardingSection) obj).viewModelFactory.create();
            default:
                HubOnboardingSection.Companion companion = HubOnboardingSection.Companion;
                ((HubOnboardingViewModel) obj).onDismissed();
                return Unit.INSTANCE;
        }
    }
}
