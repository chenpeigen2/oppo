package com.android.compose.gesture;

import androidx.compose.ui.layout.Placeable;
import com.android.mechanics.MotionValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OverscrollToDismissNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ OverscrollToDismissNode f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        MotionValue motionValue = this.f$1.motionValue;
        if (motionValue == null) {
            motionValue = null;
        }
        placementScope.place(placeable, (int) motionValue.getOutput(), 0, 0.0f);
        return Unit.INSTANCE;
    }
}
