package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.graphics.Region;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmallScreenCaptureRecordContentKt$fillBoundsInWindowIf$1$1 implements Function1 {
    public /* synthetic */ Region $region;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Rect rectBoundsInWindow = LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates) obj, true);
        this.$region.set(MathKt.roundToInt(rectBoundsInWindow.getLeft()), MathKt.roundToInt(rectBoundsInWindow.getTop()), MathKt.roundToInt(rectBoundsInWindow.getRight()), MathKt.roundToInt(rectBoundsInWindow.getBottom()));
        return Unit.INSTANCE;
    }
}
