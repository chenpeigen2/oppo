package com.android.systemui.touchpad.tutorial.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialScreenConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class GestureTutorialScreenKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ TutorialScreenConfig f$0;
    public /* synthetic */ Flow f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Flow f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TutorialScreenConfig tutorialScreenConfig = this.f$0;
        Flow flow = this.f$1;
        Function1 function1 = this.f$2;
        Flow flow2 = this.f$3;
        Function0 function0 = this.f$4;
        Function0 function02 = this.f$5;
        Function0 function03 = this.f$6;
        Function1 function12 = this.f$7;
        int i = this.f$8;
        int i2 = this.f$9;
        ((Integer) obj2).intValue();
        GestureTutorialScreenKt.GestureTutorialScreen(tutorialScreenConfig, flow, function1, flow2, function0, function02, function03, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
