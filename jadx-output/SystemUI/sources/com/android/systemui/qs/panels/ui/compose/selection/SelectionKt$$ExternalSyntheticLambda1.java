package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        State state = this.f$0;
        switch (i) {
            case 0:
                return Float.valueOf(((Number) state.getValue()).floatValue());
            case 1:
                return Float.valueOf(((Number) state.getValue()).floatValue());
            default:
                return Offset.m2828boximpl(((Offset) state.getValue()).packedValue);
        }
    }
}
