package com.android.systemui.inputdevice.tutorial.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActionTutorialContentKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ TutorialActionState f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ TutorialScreenConfig f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TutorialActionState tutorialActionState = this.f$0;
        Function0 function0 = this.f$1;
        TutorialScreenConfig tutorialScreenConfig = this.f$2;
        Function1 function1 = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).intValue();
        ActionTutorialContentKt.ActionTutorialContent(tutorialActionState, function0, tutorialScreenConfig, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
