package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ToggleButtonDefaults;
import androidx.compose.material3.ToggleButtonKt;
import androidx.compose.material3.ToggleButtonShapes;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ RoundedCornerShape f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Function3 f$4;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        RoundedCornerShape roundedCornerShape = this.f$0;
        Modifier modifier = this.f$1;
        boolean z = this.f$2;
        Function1 function1 = this.f$3;
        Function3 function3 = this.f$4;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1478796677, iIntValue, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.ToggleToolbarButton.<anonymous> (SmallScreenCaptureRecordContent.kt:436)");
        }
        ToggleButtonShapes toggleButtonShapes = new ToggleButtonShapes(roundedCornerShape, roundedCornerShape, roundedCornerShape);
        ToggleButtonDefaults toggleButtonDefaults = ToggleButtonDefaults.INSTANCE;
        long jM3027getTransparent0d7_KjU = Color.Companion.m3027getTransparent0d7_KjU();
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ToggleButtonKt.ToggleButton(z, function1, PaddingKt.m464padding3ABfNKs(SizeKt.m504size3ABfNKs(modifier, Dp.m4514constructorimpl(48.0f)), Dp.m4514constructorimpl(6.0f)), false, toggleButtonShapes, toggleButtonDefaults.m1751tonalToggleButtonColors5tl4gsc(jM3027getTransparent0d7_KjU, materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), 0L, 0L, materialTheme.getColorScheme(composer, 0).m1185getSecondary0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1168getOnSecondary0d7_KjU(), composer, 6, 12), null, null, PaddingKt.m458PaddingValues0680j_4(Dp.m4514constructorimpl(6.0f)), null, function3, composer, 100663296, 0, 712);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
