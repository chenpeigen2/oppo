package com.android.systemui.flashlight.ui.composable;

import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ IntRange f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        IntRange intRange = this.f$0;
        return Float.valueOf((((Number) this.f$1.getValue()).floatValue() - intRange.getFirst()) / (intRange.getLast() - intRange.getFirst()));
    }
}
