package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinInputDisplayKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ PinBouncerViewModel f$0;
    public /* synthetic */ ShapeAnimations f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ State f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PinBouncerViewModel pinBouncerViewModel = this.f$0;
        ShapeAnimations shapeAnimations = this.f$1;
        Modifier modifier = this.f$2;
        State state = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(406304007, iIntValue, -1, "com.android.systemui.bouncer.ui.composable.PinInputDisplay.<anonymous> (PinInputDisplay.kt:147)");
            }
            Integer num = (Integer) state.getValue();
            if (num == null) {
                composer.startReplaceGroup(-383870965);
                PinInputDisplayKt.RegularPinInputDisplay(pinBouncerViewModel, shapeAnimations, modifier, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-383868109);
                PinInputDisplayKt.HintingPinInputDisplay(pinBouncerViewModel, shapeAnimations, num.intValue(), modifier, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
