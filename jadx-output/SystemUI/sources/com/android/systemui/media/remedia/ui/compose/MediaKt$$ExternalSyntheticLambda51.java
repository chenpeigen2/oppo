package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda51 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ SliderColors f$2;

    public /* synthetic */ MediaKt$$ExternalSyntheticLambda51(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) this.f$1;
                SliderColors sliderColors = this.f$2;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-814412070, iIntValue, -1, "com.android.systemui.media.remedia.ui.compose.Navigation.<anonymous>.<anonymous>.<anonymous> (Media.kt:1084)");
                    }
                    if (z) {
                        composer.startReplaceGroup(120334373);
                        MediaKt.SeekBarThumb(mutableInteractionSource, sliderColors, null, composer, 6);
                    } else {
                        composer.startReplaceGroup(73355144);
                    }
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                MediaNavigationViewModel mediaNavigationViewModel = (MediaNavigationViewModel) this.f$1;
                SliderColors sliderColors2 = this.f$2;
                boolean z2 = this.f$0;
                SliderState sliderState = (SliderState) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? composer2.changed(sliderState) : composer2.changedInstance(sliderState) ? 4 : 2;
                }
                if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-680825159, iIntValue2, -1, "com.android.systemui.media.remedia.ui.compose.Navigation.<anonymous>.<anonymous>.<anonymous> (Media.kt:1092)");
                    }
                    MediaKt.m6116SeekBarTrackXTfNENU(sliderState, ((MediaNavigationViewModel.Showing) mediaNavigationViewModel).isSquiggly, sliderColors2, z2, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, composer2, 24584 | (iIntValue2 & 14));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
