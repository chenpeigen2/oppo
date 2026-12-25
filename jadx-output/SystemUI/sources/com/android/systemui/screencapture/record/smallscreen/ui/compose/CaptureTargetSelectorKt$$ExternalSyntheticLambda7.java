package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CaptureTargetSelectorKt$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MutableState mutableState = this.f$0;
        switch (i) {
            case 0:
                mutableState.setValue(Integer.valueOf((int) (((LayoutCoordinates) obj).mo3828getSizeYbymL2g() >> 32)));
                return Unit.INSTANCE;
            default:
                return Integer.valueOf(((Number) mutableState.getValue()).intValue());
        }
    }
}
