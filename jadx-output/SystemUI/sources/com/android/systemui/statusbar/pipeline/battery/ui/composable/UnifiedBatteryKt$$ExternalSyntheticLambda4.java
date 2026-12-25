package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import android.graphics.Rect;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.spatial.RelativeLayoutBounds;
import androidx.compose.ui.unit.IntRect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UnifiedBatteryKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        IntRect boundsInScreen = ((RelativeLayoutBounds) obj).getBoundsInScreen();
        mutableState.setValue(new Rect(boundsInScreen.getLeft(), boundsInScreen.getTop(), boundsInScreen.getRight(), boundsInScreen.getBottom()));
        return Unit.INSTANCE;
    }
}
