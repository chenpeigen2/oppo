package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.qs.panels.ui.viewmodel.TextFeedbackContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ToolbarKt$$ExternalSyntheticLambda14 implements Function3 {
    public /* synthetic */ TextFeedbackContentViewModel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TextFeedbackContentViewModel textFeedbackContentViewModel = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1794824014, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.ToolbarTextFeedback.<anonymous>.<anonymous> (Toolbar.kt:332)");
        }
        TextFeedbackKt.TextFeedback(textFeedbackContentViewModel.getTextFeedback(), null, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
