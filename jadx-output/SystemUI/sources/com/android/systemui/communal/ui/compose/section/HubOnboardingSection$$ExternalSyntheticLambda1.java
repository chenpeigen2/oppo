package com.android.systemui.communal.ui.compose.section;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.communal.ui.compose.section.HubOnboardingSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HubOnboardingSection$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HubOnboardingSection f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ HubOnboardingSection$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                HubOnboardingSection hubOnboardingSection = this.f$0;
                int i = this.f$1;
                ((Integer) obj2).getClass();
                HubOnboardingSection.Companion companion = HubOnboardingSection.Companion;
                hubOnboardingSection.BottomSheet((Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                HubOnboardingSection hubOnboardingSection2 = this.f$0;
                int i2 = this.f$1;
                ((Integer) obj2).getClass();
                HubOnboardingSection.Companion companion2 = HubOnboardingSection.Companion;
                hubOnboardingSection2.BottomSheet((Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
