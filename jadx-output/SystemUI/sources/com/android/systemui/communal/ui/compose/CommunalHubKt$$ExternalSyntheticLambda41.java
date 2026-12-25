package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda41 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ State f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        MutableState mutableState = this.f$1;
        State state = this.f$2;
        Offset offset = (Offset) obj;
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) mutableState.getValue();
        Rect rectBoundsInWindow = layoutCoordinates != null ? LayoutCoordinatesKt.boundsInWindow(layoutCoordinates, true) : null;
        boolean z = false;
        if (((Boolean) state.getValue()).booleanValue() && rectBoundsInWindow != null) {
            float f = i;
            float bottom = rectBoundsInWindow.getBottom();
            long j = offset.packedValue;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            z = (fIntBitsToFloat < f) & (fIntBitsToFloat >= 0.0f) & (fIntBitsToFloat2 >= 0.0f) & (fIntBitsToFloat2 < bottom);
        }
        return Boolean.valueOf(z);
    }
}
