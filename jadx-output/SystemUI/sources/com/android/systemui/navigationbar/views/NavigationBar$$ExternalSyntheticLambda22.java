package com.android.systemui.navigationbar.views;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NavigationBar$$ExternalSyntheticLambda22 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ NavigationBar f$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        NavigationBar navigationBar = this.f$0;
        if (navigationBar.mStartingQuickSwitchRotation == -1) {
            return;
        }
        RectF rectFComputeHomeHandleBounds = navigationBar.mOrientationHandle.computeHomeHandleBounds();
        navigationBar.mOrientationHandle.mapRectFromViewToScreenCoords(rectFComputeHomeHandleBounds, true);
        Rect rect = new Rect();
        rectFComputeHomeHandleBounds.roundOut(rect);
        navigationBar.setOrientedHandleSamplingRegion(rect);
    }
}
