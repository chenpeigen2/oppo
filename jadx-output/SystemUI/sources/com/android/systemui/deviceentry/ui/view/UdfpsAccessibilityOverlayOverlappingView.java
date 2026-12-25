package com.android.systemui.deviceentry.ui.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UdfpsAccessibilityOverlayOverlappingView extends View {
    private Rect overlappingAccessibilityViewBounds;

    public UdfpsAccessibilityOverlayOverlappingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        Rect rect = this.overlappingAccessibilityViewBounds;
        if (rect == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return true;
    }

    public final void setOverlappingAccessibilityViewBounds(Rect rect) {
        this.overlappingAccessibilityViewBounds = rect;
    }
}
