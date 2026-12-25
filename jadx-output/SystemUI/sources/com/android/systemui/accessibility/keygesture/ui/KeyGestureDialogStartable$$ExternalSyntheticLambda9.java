package com.android.systemui.accessibility.keygesture.ui;

import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.PainterResources_androidKt;
import com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyGestureDialogStartable$$ExternalSyntheticLambda9 implements Function3 {
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        KeyGestureDialogStartable.Companion companion = KeyGestureDialogStartable.Companion;
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1337723769, iIntValue, -1, "com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.TextWithIcon.<anonymous> (KeyGestureDialogStartable.kt:418)");
            }
            IconKt.m1371Iconww6aTOc(PainterResources_androidKt.painterResource(i, composer, 0), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1173getOnSurfaceVariant0d7_KjU(), composer, 56, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
