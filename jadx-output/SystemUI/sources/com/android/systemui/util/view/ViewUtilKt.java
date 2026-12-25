package com.android.systemui.util.view;

import android.graphics.Rect;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ViewUtilKt {
    public static final void viewBoundsOnScreen(View view, Rect rect) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        rect.set(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }

    public static final Rect viewBoundsOnScreen(View view) {
        Rect rect = new Rect();
        viewBoundsOnScreen(view, rect);
        return rect;
    }
}
