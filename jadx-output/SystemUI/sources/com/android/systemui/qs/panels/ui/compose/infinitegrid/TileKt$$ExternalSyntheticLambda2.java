package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.State;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.qs.panels.ui.compose.BounceableInfo;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        State state = this.f$0;
        switch (i) {
            case 0:
                return Dp.m4512boximpl(((Dp) state.getValue()).value);
            case 1:
                return Float.valueOf(((BounceableInfo) state.getValue()).getBounceable().getIconBounceScale());
            default:
                return Float.valueOf(((BounceableInfo) state.getValue()).getBounceable().getTextBounceScale());
        }
    }
}
