package com.android.systemui.inputdevice.tutorial.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.airbnb.lottie.compose.LottieDynamicProperties;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TutorialAnimationKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ TutorialActionState.Finished f$0;
    public /* synthetic */ LottieDynamicProperties f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        TutorialAnimationKt.SuccessAnimation(this.f$0, this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(65));
        return Unit.INSTANCE;
    }
}
