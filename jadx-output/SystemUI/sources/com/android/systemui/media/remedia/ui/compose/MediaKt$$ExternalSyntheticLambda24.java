package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.systemui.media.remedia.ui.viewmodel.MediaGutsButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda24 implements Function3 {
    public /* synthetic */ MediaGutsButtonViewModel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MediaGutsButtonViewModel mediaGutsButtonViewModel = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1990520631, iIntValue, -1, "com.android.systemui.media.remedia.ui.compose.CardGuts.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Media.kt:1432)");
            }
            String text = mediaGutsButtonViewModel.getText();
            if (text == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return null;
            }
            TextKt.m1734TextNvy7gAk(text, null, Color.Companion.m3029getWhite0d7_KjU(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 0).getLabelMedium(), composer, 24960, 0, 131050);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
