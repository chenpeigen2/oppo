package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SliderIconKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ Function3 f$0;
    public /* synthetic */ BoxScopeInstance f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function3 function3 = this.f$0;
        BoxScopeInstance boxScopeInstance = this.f$1;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-513573419, iIntValue, -1, "com.android.systemui.volume.ui.compose.slider.SliderIcon.<anonymous>.<anonymous> (SliderIcon.kt:63)");
        }
        function3.invoke(boxScopeInstance, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
