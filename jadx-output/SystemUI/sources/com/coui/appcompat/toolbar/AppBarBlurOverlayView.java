package com.coui.appcompat.toolbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.support.toolbar.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class AppBarBlurOverlayView extends View {
    private static final float EXTRA_HEIGHT_DP_FIXED = 8.0f;
    private static final float EXTRA_HEIGHT_DP_SCROLL_DRIVEN = 24.0f;
    private int mExtraHeightPx;
    private boolean mScrollDrivenAlphaEnabled;

    public AppBarBlurOverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mScrollDrivenAlphaEnabled = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AppBarBlurOverlayView, i, 0);
            this.mScrollDrivenAlphaEnabled = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mExtraHeightPx = computeExtraHeightPx(context, this.mScrollDrivenAlphaEnabled);
        setClickable(false);
        setFocusable(false);
        setFocusableInTouchMode(false);
        setImportantForAccessibility(2);
        applyInitialAlpha();
    }

    private void applyInitialAlpha() {
        setAlpha(this.mScrollDrivenAlphaEnabled ? 0.0f : 1.0f);
    }

    private int computeExtraHeightPx(Context context, boolean z) {
        return Math.round(TypedValue.applyDimension(1, z ? EXTRA_HEIGHT_DP_SCROLL_DRIVEN : EXTRA_HEIGHT_DP_FIXED, context.getResources().getDisplayMetrics()));
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public int getExtraHeightPx() {
        return this.mExtraHeightPx;
    }

    public boolean isScrollDrivenAlphaEnabled() {
        return this.mScrollDrivenAlphaEnabled;
    }

    public void setExtraHeightPx(int i) {
        int iMax = Math.max(0, i);
        if (this.mExtraHeightPx != iMax) {
            this.mExtraHeightPx = iMax;
            requestLayout();
        }
    }

    public AppBarBlurOverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppBarBlurOverlayView(Context context) {
        this(context, null);
    }
}
