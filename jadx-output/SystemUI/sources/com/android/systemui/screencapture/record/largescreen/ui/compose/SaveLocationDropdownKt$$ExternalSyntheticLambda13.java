package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.compose.IconKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SaveLocationDropdownKt$$ExternalSyntheticLambda13 implements Function2 {
    public /* synthetic */ Icon.Loaded f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Icon.Loaded loaded = this.f$0;
        boolean z = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2034753964, iIntValue, -1, "com.android.systemui.screencapture.record.largescreen.ui.compose.Item.<anonymous> (SaveLocationDropdown.kt:227)");
            }
            if (loaded == null) {
                composer.startReplaceGroup(-1813043188);
            } else {
                composer.startReplaceGroup(-1813043187);
                if (z) {
                    composer.startReplaceGroup(-1187803831);
                    IconKt.m5562IconFNF3uiM(loaded, null, 0L, composer, 0, 6);
                } else {
                    composer.startReplaceGroup(-1197126368);
                }
                composer.endReplaceGroup();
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
