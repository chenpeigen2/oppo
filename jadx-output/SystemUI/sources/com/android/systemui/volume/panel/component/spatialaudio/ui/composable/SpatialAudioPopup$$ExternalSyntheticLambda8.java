package com.android.systemui.volume.panel.component.spatialaudio.ui.composable;

import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import com.android.systemui.common.ui.compose.IconKt;
import com.android.systemui.volume.panel.component.spatial.ui.viewmodel.SpatialAudioButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SpatialAudioPopup$$ExternalSyntheticLambda8 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SpatialAudioPopup$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Object obj4 = this.f$0;
        switch (i) {
            case 0:
                SpatialAudioButtonViewModel spatialAudioButtonViewModel = (SpatialAudioButtonViewModel) obj4;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(666734551, iIntValue, -1, "com.android.systemui.volume.panel.component.spatialaudio.ui.composable.SpatialAudioPopup.Content.<anonymous>.<anonymous>.<anonymous> (SpatialAudioPopup.kt:96)");
                    }
                    IconKt.m5562IconFNF3uiM(spatialAudioButtonViewModel.getButton().getIcon(), null, 0L, composer, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                String str = (String) obj4;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2005226806, iIntValue2, -1, "com.android.systemui.volume.panel.component.spatialaudio.ui.composable.SpatialAudioPopup.Content.<anonymous>.<anonymous>.<anonymous> (SpatialAudioPopup.kt:98)");
                    }
                    TextKt.m1734TextNvy7gAk(str, null, ((Color) composer2.consume(ContentColorKt.getLocalContentColor())).value, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), 0L, TextOverflow.Companion.m4485getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 0).getLabelMedium(), composer2, 0, 24960, 109562);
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
