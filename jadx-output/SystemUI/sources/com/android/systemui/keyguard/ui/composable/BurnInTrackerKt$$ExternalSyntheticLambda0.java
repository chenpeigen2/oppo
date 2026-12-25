package com.android.systemui.keyguard.ui.composable;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.ui.unit.Density;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BurnInTrackerKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int top;
        switch (this.$r8$classId) {
            case 0:
                top = WindowInsetsKt.union((WindowInsets) this.f$0, (WindowInsets) this.f$1).getTop((Density) this.f$2);
                break;
            default:
                top = Math.max(((Number) ((BurnInTrackerKt$$ExternalSyntheticLambda0) this.f$2).invoke()).intValue(), MathKt.roundToInt((float) Math.ceil(Math.min(((Float) this.f$0) != null ? r0.floatValue() : 0.0f, ((Float) this.f$1) != null ? r1.floatValue() : 0.0f))));
                break;
        }
        return Integer.valueOf(top);
    }
}
