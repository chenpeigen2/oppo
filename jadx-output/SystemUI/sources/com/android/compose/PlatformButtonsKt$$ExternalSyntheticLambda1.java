package com.android.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PlatformButtonsKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Drawable f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ IconButtonColors f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Drawable drawable = this.f$0;
        String str = this.f$1;
        IconButtonColors iconButtonColors = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1588772192, iIntValue, -1, "com.android.compose.PlatformIconButton.<anonymous> (PlatformButtons.kt:141)");
            }
            IconKt.m1371Iconww6aTOc(DrawablePainterKt.rememberDrawablePainter(drawable, composer, 0), str, (Modifier) null, iconButtonColors.m1336getContentColor0d7_KjU(), composer, 8, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
