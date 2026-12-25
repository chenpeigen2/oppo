package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda16 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((Placeable.PlacementScope) obj).place(this.f$0, MathKt.roundToInt(this.f$1), MathKt.roundToInt(this.f$2), 0.0f);
        return Unit.INSTANCE;
    }
}
