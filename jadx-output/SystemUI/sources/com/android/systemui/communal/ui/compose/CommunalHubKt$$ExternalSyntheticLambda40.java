package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda40 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ MutableState f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Rect rectBoundsInWindow;
        MutableState mutableState = this.f$0;
        MutableState mutableState2 = this.f$1;
        State state = this.f$2;
        MutableState mutableState3 = this.f$3;
        IntRect intRect = (IntRect) obj;
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) mutableState.getValue();
        Offset offsetM2828boximpl = null;
        Offset offsetM2828boximpl2 = layoutCoordinates != null ? Offset.m2828boximpl(LayoutCoordinatesKt.positionInWindow(layoutCoordinates)) : null;
        LayoutCoordinates layoutCoordinates2 = (LayoutCoordinates) mutableState2.getValue();
        if (layoutCoordinates2 != null && (rectBoundsInWindow = LayoutCoordinatesKt.boundsInWindow(layoutCoordinates2, true)) != null) {
            offsetM2828boximpl = Offset.m2828boximpl(rectBoundsInWindow.m2851getCenterF1C5BW0());
        }
        return Boolean.valueOf(((Boolean) state.getValue()).booleanValue() && offsetM2828boximpl2 != null && offsetM2828boximpl != null && intRect.m4569translategyyYBs(IntOffsetKt.m4556roundk4lQ0M(Offset.m2835plusMKHz9U(offsetM2828boximpl2.packedValue, CommunalHubKt.CommunalHub$lambda$14(mutableState3)))).m4558containsgyyYBs(IntOffsetKt.m4556roundk4lQ0M(offsetM2828boximpl.packedValue)));
    }
}
