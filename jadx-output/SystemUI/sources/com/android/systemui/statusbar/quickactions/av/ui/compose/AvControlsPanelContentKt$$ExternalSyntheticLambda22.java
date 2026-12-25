package com.android.systemui.statusbar.quickactions.av.ui.compose;

import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.PainterResources_androidKt;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AvControlsPanelContentKt$$ExternalSyntheticLambda22 implements Function3 {
    public /* synthetic */ ButtonViewModel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ButtonViewModel buttonViewModel = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-558200055, iIntValue, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.SimpleButton.<anonymous>.<anonymous> (AvControlsPanelContent.kt:198)");
            }
            Integer image = buttonViewModel.getState().getImage();
            if (image == null) {
                composer.startReplaceGroup(775571505);
            } else {
                composer.startReplaceGroup(775571506);
                IconKt.m1371Iconww6aTOc(PainterResources_androidKt.painterResource(image.intValue(), composer, 0), (String) null, (Modifier) null, 0L, composer, 56, 12);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
