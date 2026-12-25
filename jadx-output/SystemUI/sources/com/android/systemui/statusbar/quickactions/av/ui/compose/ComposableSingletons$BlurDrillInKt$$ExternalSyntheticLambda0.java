package com.android.systemui.statusbar.quickactions.av.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Shape;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ComposableSingletons$BlurDrillInKt$$ExternalSyntheticLambda0 implements Function4 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ComposableSingletons$BlurDrillInKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        Shape shape = (Shape) obj;
        ButtonViewModel buttonViewModel = (ButtonViewModel) obj2;
        Composer composer = (Composer) obj3;
        Integer num = (Integer) obj4;
        switch (this.$r8$classId) {
            case 0:
                int iIntValue = num.intValue();
                if ((iIntValue & 6) == 0) {
                    i = iIntValue | (composer.changed(shape) ? 4 : 2);
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= (iIntValue & 64) == 0 ? composer.changed(buttonViewModel) : composer.changedInstance(buttonViewModel) ? 32 : 16;
                }
                if (composer.shouldExecute((i & 147) != 146, i & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1795894570, i, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.ComposableSingletons$BlurDrillInKt.lambda$-1795894570.<anonymous> (BlurDrillIn.kt:59)");
                    }
                    BlurDrillInKt.BlurSelectionButton(shape, buttonViewModel, composer, i & 126);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                int iIntValue2 = num.intValue();
                if ((iIntValue2 & 6) == 0) {
                    i2 = iIntValue2 | (composer.changed(shape) ? 4 : 2);
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= (iIntValue2 & 64) == 0 ? composer.changed(buttonViewModel) : composer.changedInstance(buttonViewModel) ? 32 : 16;
                }
                if (composer.shouldExecute((i2 & 147) != 146, i2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(88285462, i2, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.ComposableSingletons$StudioLookDrillInKt.lambda$88285462.<anonymous> (StudioLookDrillIn.kt:63)");
                    }
                    StudioLookDrillInKt.StudioLookSwitch(shape, buttonViewModel, composer, i2 & 126);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
