package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CaptureTargetSelectorKt$$ExternalSyntheticLambda15 implements Function0 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = this.f$0;
        int i = this.f$1;
        this.f$2.setValue(Boolean.FALSE);
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }
}
