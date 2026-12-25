package com.android.systemui.inputdevice.tutorial.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActionTutorialContentKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TutorialActionState f$0;
    public /* synthetic */ TutorialScreenConfig f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                TutorialActionState tutorialActionState = this.f$0;
                TutorialScreenConfig tutorialScreenConfig = this.f$1;
                boolean z = this.f$2;
                Modifier modifier = this.f$3;
                int i = this.f$4;
                ((Integer) obj2).getClass();
                ActionTutorialContentKt.VerticalDescriptionAndAnimation(tutorialActionState, tutorialScreenConfig, z, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                TutorialActionState tutorialActionState2 = this.f$0;
                TutorialScreenConfig tutorialScreenConfig2 = this.f$1;
                boolean z2 = this.f$2;
                Modifier modifier2 = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).getClass();
                ActionTutorialContentKt.HorizontalDescriptionAndAnimation(tutorialActionState2, tutorialScreenConfig2, z2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
