package com.android.systemui.common.ui.compose.windowinsets;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.WindowInsets;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenDecorProviderKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Context f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CutoutLocation cutoutLocation;
        android.view.DisplayCutout displayCutout;
        Function0 function0 = this.f$0;
        Context context = this.f$1;
        WindowInsets windowInsets = (WindowInsets) function0.invoke();
        Rect boundingRectTop = (windowInsets == null || (displayCutout = windowInsets.getDisplayCutout()) == null) ? null : displayCutout.getBoundingRectTop();
        int i = boundingRectTop != null ? boundingRectTop.right - boundingRectTop.left : 0;
        int i2 = boundingRectTop != null ? boundingRectTop.left : 0;
        int i3 = boundingRectTop != null ? boundingRectTop.top : 0;
        int i4 = boundingRectTop != null ? boundingRectTop.right : 0;
        int i5 = boundingRectTop != null ? boundingRectTop.bottom : 0;
        if (i <= 0) {
            cutoutLocation = CutoutLocation.NONE;
        } else if (i2 <= 0) {
            cutoutLocation = CutoutLocation.LEFT;
        } else {
            Point point = new Point();
            Display display = context.getDisplay();
            if (display == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return null;
            }
            display.getRealSize(point);
            cutoutLocation = i4 >= point.x ? CutoutLocation.RIGHT : CutoutLocation.CENTER;
        }
        return new DisplayCutout(i2, i3, i4, i5, cutoutLocation, windowInsets != null ? windowInsets.getDisplayCutout() : null);
    }
}
