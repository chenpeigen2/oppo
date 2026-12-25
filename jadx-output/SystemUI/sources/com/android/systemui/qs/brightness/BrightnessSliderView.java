package com.android.systemui.qs.brightness;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import androidx.annotation.Keep;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.qs.brightness.ToggleSeekBar;
import java.util.Collections;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class BrightnessSliderView extends FrameLayout {
    public DispatchTouchEventListener mListener;
    public Gefingerpoken mOnInterceptListener;
    public Drawable mProgressDrawable;
    public float mScale;
    public ToggleSeekBar mSlider;
    public final Rect mSystemGestureExclusionRect;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DispatchTouchEventListener {
        boolean onDispatchTouchEvent(MotionEvent motionEvent);
    }

    public BrightnessSliderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mScale = 1.0f;
        this.mSystemGestureExclusionRect = new Rect();
    }

    public final void applySliderScale() {
        Drawable drawable = this.mProgressDrawable;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int intrinsicHeight = (int) (this.mProgressDrawable.getIntrinsicHeight() * this.mScale);
            int intrinsicHeight2 = (this.mProgressDrawable.getIntrinsicHeight() - intrinsicHeight) / 2;
            this.mProgressDrawable.setBounds(bounds.left, intrinsicHeight2, bounds.right, intrinsicHeight + intrinsicHeight2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DispatchTouchEventListener dispatchTouchEventListener = this.mListener;
        if (dispatchTouchEventListener != null) {
            dispatchTouchEventListener.onDispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getMax() {
        return this.mSlider.getMax();
    }

    @Keep
    public float getSliderScaleY() {
        return this.mScale;
    }

    public int getValue() {
        return this.mSlider.getProgress();
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        setLayerType(2, null);
        ToggleSeekBar toggleSeekBar = (ToggleSeekBar) requireViewById(R.id.slider);
        this.mSlider = toggleSeekBar;
        toggleSeekBar.setAccessibilityLabel(getContentDescription().toString());
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.rounded_slider_boundary_offset);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        int i = -dimensionPixelSize;
        marginLayoutParams.setMargins(i, i, i, i);
        setLayoutParams(marginLayoutParams);
        setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        try {
            this.mProgressDrawable = ((LayerDrawable) ((DrawableWrapper) ((LayerDrawable) this.mSlider.getProgressDrawable()).findDrawableByLayerId(android.R.id.progress)).getDrawable()).findDrawableByLayerId(R.id.slider_foreground);
        } catch (Exception unused) {
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Gefingerpoken gefingerpoken = this.mOnInterceptListener;
        return gefingerpoken != null ? gefingerpoken.onInterceptTouchEvent(motionEvent) : super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        super.onLayout(z, i, i2, i3, i4);
        applySliderScale();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.notification_side_paddings);
        this.mSystemGestureExclusionRect.set(-dimensionPixelSize, 0, (i3 - i) + dimensionPixelSize, i4 - i2);
        setSystemGestureExclusionRects(Collections.singletonList(this.mSystemGestureExclusionRect));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent viewParent = ((FrameLayout) this).mParent;
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setAdminBlocker(ToggleSeekBar.AdminBlocker adminBlocker) {
        this.mSlider.setAdminBlocker(adminBlocker);
    }

    public void setMax(int i) {
        this.mSlider.setMax(i);
    }

    public void setOnDispatchTouchEventListener(DispatchTouchEventListener dispatchTouchEventListener) {
        this.mListener = dispatchTouchEventListener;
    }

    public void setOnInterceptListener(Gefingerpoken gefingerpoken) {
        this.mOnInterceptListener = gefingerpoken;
    }

    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.mSlider.setOnSeekBarChangeListener(onSeekBarChangeListener);
    }

    @Keep
    public void setSliderScaleY(float f) {
        if (f != this.mScale) {
            this.mScale = f;
            applySliderScale();
        }
    }

    public void setValue(int i) {
        this.mSlider.setProgress(i);
    }

    public BrightnessSliderView(Context context) {
        this(context, null);
    }
}
