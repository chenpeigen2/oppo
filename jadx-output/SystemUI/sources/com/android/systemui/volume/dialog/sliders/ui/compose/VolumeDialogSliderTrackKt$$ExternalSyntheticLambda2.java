package com.android.systemui.volume.dialog.sliders.ui.compose;

import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogSliderTrackKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Function4 f$0;
    public /* synthetic */ BoxScopeInstance f$1;
    public /* synthetic */ TrackMeasurePolicy f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function4 function4 = this.f$0;
        BoxScopeInstance boxScopeInstance = this.f$1;
        TrackMeasurePolicy trackMeasurePolicy = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1290978806, iIntValue, -1, "com.android.systemui.volume.dialog.sliders.ui.compose.TrackIcon.<anonymous>.<anonymous> (VolumeDialogSliderTrack.kt:168)");
            }
            function4.invoke(boxScopeInstance, trackMeasurePolicy, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
