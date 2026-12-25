package com.android.systemui.shade.ui.composable;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import com.android.mechanics.behavior.VerticalExpandContainerSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OverlayShadeKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ VerticalExpandContainerSpec f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ Function3 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VerticalExpandContainerSpec verticalExpandContainerSpec = this.f$0;
        float f = this.f$1;
        Function3 function3 = this.f$2;
        Rect rectBoundsInWindow = LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates) obj, true);
        boolean z = verticalExpandContainerSpec.isFloating;
        float fMin = z ? Math.min(f, (rectBoundsInWindow.getBottom() - rectBoundsInWindow.getTop()) / 2.0f) : Math.min(f, rectBoundsInWindow.getBottom() - rectBoundsInWindow.getTop());
        function3.invoke(rectBoundsInWindow, Float.valueOf(z ? fMin : 0.0f), Float.valueOf(fMin));
        return Unit.INSTANCE;
    }
}
