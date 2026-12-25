package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EnableWidgetDialogKt$$ExternalSyntheticLambda2 implements Function3 {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = this.f$0;
        String str2 = this.f$1;
        Function0 function0 = this.f$2;
        Function0 function02 = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(426866617, iIntValue, -1, "com.android.systemui.communal.ui.compose.EnableWidgetDialog.<anonymous>.<anonymous>.<anonymous> (EnableWidgetDialog.kt:67)");
        }
        EnableWidgetDialogKt.DialogComposable(str, str2, function0, function02, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
