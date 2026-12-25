package com.oplus.systemui.view.orientation;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.systemui.view.orientation.OrientationHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OrientationPanelLayout extends FrameLayout implements OrientationHelper.Delegate {
    public final OrientationHelper mHelper;

    public OrientationPanelLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        OrientationHelper orientationHelper = new OrientationHelper(this);
        this.mHelper = orientationHelper;
        Configuration configuration = getResources().getConfiguration();
        if (configuration != null) {
            orientationHelper.setLayoutRtl(configuration.getLayoutDirection() == 1);
            orientationHelper.setLandscapeEnable(configuration.orientation == 1);
        }
        setClipToPadding(false);
    }

    @Override // com.oplus.systemui.view.orientation.OrientationHelper.Delegate
    public final void actualDispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // com.oplus.systemui.view.orientation.OrientationHelper.Delegate
    public final boolean actualDispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        this.mHelper.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.mHelper.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mHelper.setLayoutRtl(configuration.getLayoutDirection() == 1);
        this.mHelper.setLandscapeEnable(configuration.orientation == 1);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mHelper.bindOrientationChildren(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.mHelper.onLayoutPending();
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.mHelper.isLandscapedStyle()) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i2, i);
            setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        this.mHelper.bindOrientationChildren(view);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mHelper.unbindOrientationChildren(view);
    }

    public void setLandscape(boolean z) {
        this.mHelper.setLandscape(z);
    }

    public OrientationPanelLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OrientationPanelLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public OrientationPanelLayout(Context context) {
        this(context, null);
    }
}
