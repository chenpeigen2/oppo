package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.graphics.Bitmap;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComposableSingletons$RecordDetailsAppSelectorKt$$ExternalSyntheticLambda0 implements Function4 {
    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Bitmap bitmap = (Bitmap) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-240916272, iIntValue, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.ComposableSingletons$RecordDetailsAppSelectorKt.lambda$-240916272.<anonymous> (RecordDetailsAppSelector.kt:206)");
        }
        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null);
        if (bitmap == null) {
            composer.startReplaceGroup(-246194229);
            SpacerKt.Spacer(modifierFillMaxSize$default, composer, 6);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-246112978);
            ImageKt.m171Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bitmap), null, modifierFillMaxSize$default, null, null, 0.0f, null, 0, composer, 432, 248);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
