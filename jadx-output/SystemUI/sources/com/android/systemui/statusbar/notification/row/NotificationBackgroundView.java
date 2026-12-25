package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;
import com.android.internal.util.ContrastColorUtil;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.common.shared.colors.SurfaceEffectColors;
import com.android.systemui.util.ColorUtilKt;
import com.android.systemui.util.DrawableDumpKt;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationBackgroundView extends View implements Dumpable {
    public int mActualHeight;
    public int mActualWidth;
    public Drawable mBackground;
    public boolean mBottomAmountClips;
    public boolean mBottomIsRounded;
    public int mBottomOverlap;
    public int mClipBottomAmount;
    public int mClipTopAmount;
    public final float[] mCornerRadii;
    public final ColorStateList mDarkColoredStatefulColors;
    public final boolean mDontModifyCorners;
    public int mDrawableAlpha;
    public int mExpandAnimationHeight;
    public boolean mExpandAnimationRunning;
    public int mExpandAnimationWidth;
    public final NotificationBackgroundViewExt mExt;
    public final float[] mFocusOverlayCornerRadii;
    public final float mFocusOverlayStroke;
    public final ColorStateList mLightColoredStatefulColors;
    public final int mNormalColor;
    protected View.OnAttachStateChangeListener mOnAttachStateChangeListener;
    public boolean mOnKeyguard;
    public Integer mRippleColor;
    public int mTintColor;
    public int mTopOverlap;

    public NotificationBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCornerRadii = new float[8];
        this.mFocusOverlayCornerRadii = new float[8];
        this.mFocusOverlayStroke = 0.0f;
        this.mBottomAmountClips = true;
        this.mActualHeight = -1;
        this.mActualWidth = -1;
        this.mExpandAnimationWidth = -1;
        this.mExpandAnimationHeight = -1;
        this.mDrawableAlpha = 255;
        this.mOnKeyguard = true;
        this.mDontModifyCorners = getResources().getBoolean(R.bool.config_clipNotificationsToOutline);
        this.mLightColoredStatefulColors = getResources().getColorStateList(R.color.notification_state_color_light);
        this.mDarkColoredStatefulColors = getResources().getColorStateList(R.color.notification_state_color_dark);
        this.mNormalColor = SurfaceEffectColors.surfaceEffect1(getContext());
        this.mFocusOverlayStroke = getResources().getDimension(R.dimen.notification_focus_stroke_width);
        NotificationBackgroundViewExt notificationBackgroundViewExt = (NotificationBackgroundViewExt) DependencyEx.sDependency.createNewInstance(NotificationBackgroundViewExt.class);
        this.mExt = notificationBackgroundViewExt;
        notificationBackgroundViewExt.bindView(this, attributeSet);
    }

    private Drawable getStatefulBackgroundLayer() {
        Drawable drawable = this.mBackground;
        if (drawable instanceof LayerDrawable) {
            return ((LayerDrawable) drawable).getDrawable(1);
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationBackgroundView", "getStatefulBackgroundLayer: " + this.mBackground);
        }
        return this.mBackground;
    }

    public final void draw(Canvas canvas, Drawable drawable) {
        int i;
        if (drawable != null) {
            int actualHeight = getActualHeight();
            if (this.mBottomIsRounded && this.mBottomAmountClips && !this.mExpandAnimationRunning) {
                actualHeight -= Math.max(this.mClipBottomAmount, this.mBottomOverlap);
            }
            int i2 = actualHeight;
            boolean zIsAlignedToRight = isAlignedToRight();
            int width = getWidth();
            int actualWidth = getActualWidth();
            int i3 = zIsAlignedToRight ? width - actualWidth : 0;
            int i4 = zIsAlignedToRight ? width : actualWidth;
            if (this.mExpandAnimationRunning) {
                i3 = (int) ((width - actualWidth) / 2.0f);
                int i5 = actualWidth + i3;
                i = i2;
                this.mExt.setIconBounds(this, i3, 0, i5, i);
                i4 = i5;
            } else {
                i = i2;
            }
            int i6 = i3;
            drawable.setBounds(i6, 0, i4, i);
            drawable.draw(canvas);
            this.mExt.drawClickEffectIfNeed(i6, 0, i4, i, canvas);
            this.mExt.drawIcon(canvas);
        }
    }

    @Override // android.view.View
    public final void drawableHotspotChanged(float f, float f2) {
        Drawable drawable = this.mBackground;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        setState(getDrawableState());
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mDontModifyCorners: "), this.mDontModifyCorners, printWriter, "mClipTopAmount: "), this.mClipTopAmount, printWriter, "mClipBottomAmount: "), this.mClipBottomAmount, printWriter, "mTopOverlap: "), this.mTopOverlap, printWriter, "mBottomOverlap: "), this.mBottomOverlap, printWriter, "mCornerRadii: ");
        sbM.append(Arrays.toString(this.mCornerRadii));
        printWriter.println(sbM.toString());
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mBottomIsRounded: "), this.mBottomIsRounded, printWriter, "mBottomAmountClips: "), this.mBottomAmountClips, printWriter, "mActualWidth: "), this.mActualWidth, printWriter, "mActualHeight: "), this.mActualHeight, printWriter, "mNormalColor: ");
        sbM2.append(ColorUtilKt.hexColorString(Integer.valueOf(this.mNormalColor)));
        printWriter.println(sbM2.toString());
        printWriter.println("mTintColor: " + ColorUtilKt.hexColorString(Integer.valueOf(this.mTintColor)));
        printWriter.println("mRippleColor: " + ColorUtilKt.hexColorString(this.mRippleColor));
        printWriter.println("mBackground: " + DrawableDumpKt.dumpToString(this.mBackground));
        printWriter.println("mBackgroundBlurDrawable: " + DrawableDumpKt.dumpToString(null));
        this.mExt.dump(printWriter, strArr);
    }

    public int getActualHeight() {
        int i;
        if (this.mExpandAnimationRunning && (i = this.mExpandAnimationHeight) > -1) {
            return i;
        }
        int i2 = this.mActualHeight;
        return i2 > -1 ? i2 : getHeight();
    }

    public int getActualWidth() {
        int i;
        if (this.mExpandAnimationRunning && (i = this.mExpandAnimationWidth) > -1) {
            return i;
        }
        int i2 = this.mActualWidth;
        return i2 > -1 ? i2 : getWidth();
    }

    public Drawable getBaseBackgroundLayer() {
        Drawable drawable = this.mBackground;
        if (drawable instanceof LayerDrawable) {
            return ((LayerDrawable) drawable).getDrawable(0);
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationBackgroundView", "getBaseBackgroundLayer: " + this.mBackground);
        }
        return this.mBackground;
    }

    public Drawable getCustomBackground() {
        return this.mBackground;
    }

    public NotificationBackgroundViewExt getExt() {
        return this.mExt;
    }

    @Override // android.view.View
    public final boolean getGlobalVisibleRect(Rect rect, Point point) {
        return this.mExt.getOplusStyle() ? this.mExt.getGlobalVisibleRect(rect, point) : super.getGlobalVisibleRect(rect, point);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void invalidate(boolean z) {
        if (this.mExt.getOplusStyle() && this.mExt.shouldInterceptInvalidate()) {
            return;
        }
        super.invalidate(z);
    }

    public boolean isAlignedToRight() {
        return isLayoutRtl();
    }

    public boolean isBlurEnabled() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fMax = Math.max(this.mClipTopAmount, this.mTopOverlap);
        if (Math.max(this.mClipBottomAmount, this.mBottomOverlap) + fMax < getActualHeight() || this.mExpandAnimationRunning) {
            canvas.save();
            if (!this.mExpandAnimationRunning) {
                canvas.clipRect(0.0f, fMax, getWidth(), getActualHeight() - r1);
            }
            if (this.mExt.getOplusStyle()) {
                this.mExt.draw(canvas, this.mBackground);
                if (this.mExpandAnimationRunning) {
                    this.mExt.calculateAndDrawIcon(this, canvas);
                }
            } else {
                draw(canvas, this.mBackground);
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (this.mExt.getOplusStyle()) {
            this.mExt.onVisibilityAggregated(z);
        }
    }

    public void setActualHeight(int i) {
        if (this.mExpandAnimationRunning) {
            return;
        }
        this.mActualHeight = i;
        invalidate();
    }

    public void setActualWidth(int i) {
        this.mActualWidth = i;
    }

    public void setBlurBackgroundEnabled(boolean z) {
    }

    public void setBottomAmountClips(boolean z) {
        if (z != this.mBottomAmountClips) {
            this.mBottomAmountClips = z;
            invalidate();
        }
    }

    public void setBottomOverlap(int i) {
        this.mBottomOverlap = i;
        invalidate();
    }

    public void setClipBottomAmount(int i) {
        this.mClipBottomAmount = i;
        invalidate();
    }

    public void setClipTopAmount(int i) {
        if (this.mClipTopAmount == i) {
            return;
        }
        this.mClipTopAmount = i;
        invalidate();
    }

    public void setCustomBackground(Drawable drawable) {
        Drawable drawable2 = this.mBackground;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.mBackground);
        }
        this.mBackground = drawable;
        this.mRippleColor = null;
        if (drawable != null) {
            drawable.mutate();
            this.mBackground.setCallback(this);
            setTint(this.mTintColor);
        }
        Drawable drawable3 = this.mBackground;
        if (drawable3 instanceof RippleDrawable) {
            ((RippleDrawable) drawable3).setForceSoftware(true);
        }
        updateBackgroundRadii();
        invalidate();
    }

    public void setDrawableAlpha(int i) {
        this.mDrawableAlpha = i;
        if (this.mExpandAnimationRunning) {
            return;
        }
        this.mBackground.setAlpha(i);
    }

    public void setExpandAnimationRunning(boolean z) {
        this.mExpandAnimationRunning = z;
        Drawable drawable = this.mBackground;
        if (drawable instanceof LayerDrawable) {
            ((GradientDrawable) ((LayerDrawable) drawable).getDrawable(0)).setAntiAlias(!z);
        }
        if (!this.mExpandAnimationRunning) {
            setDrawableAlpha(this.mDrawableAlpha);
        }
        invalidate();
    }

    public void setOnKeyguard(boolean z) {
        if (z == this.mOnKeyguard) {
            return;
        }
        this.mOnKeyguard = z;
    }

    public final void setRadius(float f, float f2, boolean z) {
        float[] fArr = this.mCornerRadii;
        if (f == fArr[0] && f2 == fArr[4]) {
            return;
        }
        this.mBottomIsRounded = f2 != 0.0f;
        fArr[0] = f;
        fArr[1] = f;
        fArr[2] = f;
        fArr[3] = f;
        fArr[4] = f2;
        fArr[5] = f2;
        fArr[6] = f2;
        fArr[7] = f2;
        updateBackgroundRadii();
        this.mExt.updateRadius(f, f2);
    }

    public void setRippleColor(int i) {
        Drawable drawable = this.mBackground;
        if (!(drawable instanceof RippleDrawable)) {
            this.mRippleColor = null;
        } else {
            ((RippleDrawable) drawable).setColor(ColorStateList.valueOf(i));
            this.mRippleColor = Integer.valueOf(i);
        }
    }

    public void setState(int[] iArr) {
        Drawable drawable = this.mBackground;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.mBackground.setState(iArr);
    }

    public void setTint(int i) {
        if (this.mBackground instanceof BackgroundBlurDrawable) {
            return;
        }
        Drawable baseBackgroundLayer = getBaseBackgroundLayer();
        if (baseBackgroundLayer instanceof GradientDrawable) {
            ((GradientDrawable) baseBackgroundLayer.mutate()).setColor(i);
        } else {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationBackgroundView", "setTint: baseLayer is not GradientDrawable, type=".concat(baseBackgroundLayer.getClass().getSimpleName()));
            }
            baseBackgroundLayer.mutate().setTintMode(PorterDuff.Mode.SRC_ATOP);
            baseBackgroundLayer.setTint(i);
        }
        this.mTintColor = i;
        Drawable statefulBackgroundLayer = getStatefulBackgroundLayer();
        if (statefulBackgroundLayer != null && this.mTintColor != this.mNormalColor && (getStatefulBackgroundLayer() instanceof GradientDrawable)) {
            ((GradientDrawable) statefulBackgroundLayer.mutate()).setColor(ContrastColorUtil.isColorDark(this.mTintColor) ? this.mDarkColoredStatefulColors : this.mLightColoredStatefulColors);
        }
        invalidate();
    }

    public void setTopOverlap(int i) {
        this.mTopOverlap = i;
        invalidate();
    }

    public final void updateBackgroundRadii() {
        if (this.mDontModifyCorners) {
            return;
        }
        Drawable drawable = this.mBackground;
        if (!(drawable instanceof LayerDrawable)) {
            return;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        int i = 0;
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            ((GradientDrawable) layerDrawable.getDrawable(i2)).setCornerRadii(this.mCornerRadii);
        }
        GradientDrawable gradientDrawable = (GradientDrawable) layerDrawable.findDrawableByLayerId(R.id.notification_focus_overlay);
        if (gradientDrawable == null) {
            return;
        }
        while (true) {
            float[] fArr = this.mCornerRadii;
            int length = fArr.length;
            float[] fArr2 = this.mFocusOverlayCornerRadii;
            if (i >= length) {
                gradientDrawable.setCornerRadii(fArr2);
                return;
            } else {
                fArr2[i] = Math.max(0.0f, fArr[i] - this.mFocusOverlayStroke);
                i++;
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.mBackground) {
            return true;
        }
        NotificationBackgroundViewExt notificationBackgroundViewExt = this.mExt;
        return notificationBackgroundViewExt != null && notificationBackgroundViewExt.verifyDrawablePlus(drawable);
    }

    public void setCustomBackground(int i) {
        setCustomBackground(((View) this).mContext.getDrawable(i));
    }
}
