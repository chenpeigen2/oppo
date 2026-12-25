package com.android.systemui.util.view;

import android.graphics.Rect;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ViewUtil {
    public final void setRectToViewWindowLocation(View view, Rect rect) {
        ViewUtilKt.viewBoundsOnScreen(view, rect);
    }

    public final boolean touchIsWithinView(View view, float f, float f2) {
        int i = view.getLocationOnScreen()[0];
        int i2 = view.getLocationOnScreen()[1];
        return ((float) i) <= f && f <= ((float) (view.getWidth() + i)) && ((float) i2) <= f2 && f2 <= ((float) (view.getHeight() + i2));
    }
}
