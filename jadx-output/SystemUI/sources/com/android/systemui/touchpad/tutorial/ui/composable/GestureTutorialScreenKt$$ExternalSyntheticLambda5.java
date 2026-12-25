package com.android.systemui.touchpad.tutorial.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class GestureTutorialScreenKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ TutorialActionState f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Function3 f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function1 function1 = this.f$0;
        TutorialActionState tutorialActionState = this.f$1;
        boolean z = this.f$2;
        Function0 function0 = this.f$3;
        Modifier modifier = this.f$4;
        Function3 function3 = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        GestureTutorialScreenKt.TouchpadGesturesHandlingBox(function1, tutorialActionState, z, function0, modifier, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
