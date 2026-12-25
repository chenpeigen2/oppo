package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComposableSingletons$PreCaptureUIKt$$ExternalSyntheticLambda0 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SnackbarData snackbarData = (SnackbarData) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(snackbarData) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1629344721, iIntValue, -1, "com.android.systemui.screencapture.record.largescreen.ui.compose.ComposableSingletons$PreCaptureUIKt.lambda$-1629344721.<anonymous> (PreCaptureUI.kt:126)");
            }
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(50.0f));
            Modifier modifierM2754shadows4CzXII$default = ShadowKt.m2754shadows4CzXII$default(ShadowKt.m2754shadows4CzXII$default(SizeKt.m491height3ABfNKs(SizeKt.m509width3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(496.0f)), Dp.m4514constructorimpl(84.0f)), Dp.m4514constructorimpl(8.0f), roundedCornerShapeM637RoundedCornerShape0680j_4, ColorKt.Color(637534208), ColorKt.Color(637534208), 4), Dp.m4514constructorimpl(3.0f), roundedCornerShapeM637RoundedCornerShape0680j_4, ColorKt.Color(1291845632), ColorKt.Color(1291845632), 4);
            long jM1190getSurfaceBright0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1190getSurfaceBright0d7_KjU();
            ComposableSingletons$PreCaptureUIKt$$ExternalSyntheticLambda1 composableSingletons$PreCaptureUIKt$$ExternalSyntheticLambda1 = new ComposableSingletons$PreCaptureUIKt$$ExternalSyntheticLambda1();
            composableSingletons$PreCaptureUIKt$$ExternalSyntheticLambda1.f$0 = snackbarData;
            VarHandle.storeStoreFence();
            SurfaceKt.m1638SurfaceT9BRK9s(modifierM2754shadows4CzXII$default, roundedCornerShapeM637RoundedCornerShape0680j_4, jM1190getSurfaceBright0d7_KjU, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-962741302, true, composableSingletons$PreCaptureUIKt$$ExternalSyntheticLambda1, composer, 54), composer, 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
