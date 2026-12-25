package com.android.systemui.shared.navigationbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CanvasProperty;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.RenderNodeAnimator;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.Keep;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class KeyButtonRipple extends Drawable {
    public static final Interpolator ALPHA_OUT_INTERPOLATOR = new PathInterpolator(0.0f, 0.0f, 0.8f, 1.0f);
    public CanvasProperty mBottomProp;
    public boolean mDark;
    public boolean mDelayTouchFeedback;
    public boolean mDrawingHardwareGlow;
    public boolean mLastDark;
    public CanvasProperty mLeftProp;
    public int mMaxWidth;
    public final int mMaxWidthResource;
    public Runnable mOnInvisibleRunnable;
    public CanvasProperty mPaintProp;
    public boolean mPressed;
    public CanvasProperty mRightProp;
    public Paint mRipplePaint;
    public CanvasProperty mRxProp;
    public CanvasProperty mRyProp;
    public boolean mSpeedUpNextFade;
    public boolean mSupportHardware;
    public final int mTapTimeoutMillis;
    public final View mTargetView;
    public CanvasProperty mTopProp;
    public boolean mVisible;
    public float mGlowAlpha = 0.0f;
    public float mGlowScale = 1.0f;
    public final LogInterpolator mInterpolator = new LogInterpolator();
    public boolean mDisableHardwareDraw = false;
    public boolean mIsFoldOpenLayout = false;
    public final Handler mHandler = new Handler();
    public final HashSet mRunningAnimations = new HashSet();
    public final ArrayList mTmpArray = new ArrayList();
    public final AnonymousClass1 mExitHwTraceAnimator = new AnonymousClass1("exitHardware");
    public final AnonymousClass1 mEnterHwTraceAnimator = new AnonymousClass1("enterHardware");
    public Type mType = Type.ROUNDED_RECT;
    public final AnonymousClass1 mAnimatorListener = new AnonymousClass1(this);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class LogInterpolator implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            return 1.0f - ((float) Math.pow(400.0d, (-f) * 1.4d));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Type {
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type OVAL;
        public static final Type ROUNDED_RECT;

        static {
            Type type = new Type("OVAL", 0);
            OVAL = type;
            Type type2 = new Type("ROUNDED_RECT", 1);
            ROUNDED_RECT = type2;
            $VALUES = new Type[]{type, type2};
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public KeyButtonRipple(Context context, int i, View view) {
        this.mMaxWidthResource = i;
        this.mMaxWidth = context.getResources().getDimensionPixelSize(i);
        this.mTargetView = view;
        this.mTapTimeoutMillis = ViewConfiguration.get(view.getContext()).getTapTimeoutMillis();
    }

    private CanvasProperty<Float> getExtendEnd() {
        return isHorizontal() ? this.mRightProp : this.mBottomProp;
    }

    private int getExtendSize() {
        boolean zIsHorizontal = isHorizontal();
        Rect bounds = getBounds();
        return zIsHorizontal ? bounds.width() : bounds.height();
    }

    private CanvasProperty<Float> getExtendStart() {
        return isHorizontal() ? this.mLeftProp : this.mTopProp;
    }

    private int getFadeDuration() {
        int i = this.mSpeedUpNextFade ? 80 : 450;
        this.mSpeedUpNextFade = false;
        return i;
    }

    private float getMaxGlowAlpha() {
        return this.mLastDark ? 0.1f : 0.2f;
    }

    private Paint getRipplePaint() {
        if (this.mRipplePaint == null) {
            Paint paint = new Paint();
            this.mRipplePaint = paint;
            paint.setAntiAlias(true);
            this.mRipplePaint.setColor(this.mLastDark ? -16777216 : -1);
        }
        return this.mRipplePaint;
    }

    private int getRippleSize() {
        return Math.min(isHorizontal() ? getBounds().width() : getBounds().height(), this.mMaxWidth);
    }

    private void setExtendEnd(CanvasProperty<Float> canvasProperty) {
        if (isHorizontal()) {
            this.mRightProp = canvasProperty;
        } else {
            this.mBottomProp = canvasProperty;
        }
    }

    private void setExtendStart(CanvasProperty<Float> canvasProperty) {
        if (isHorizontal()) {
            this.mLeftProp = canvasProperty;
        } else {
            this.mTopProp = canvasProperty;
        }
    }

    private void setPressed(boolean z) {
        boolean z2 = this.mDark;
        if (z2 != this.mLastDark && z) {
            this.mRipplePaint = null;
            this.mLastDark = z2;
        }
        if (this.mSupportHardware) {
            setPressedHardware(z);
        } else {
            setPressedSoftware(z);
        }
    }

    private void setPressedHardware(boolean z) {
        if (!z) {
            exitHardware();
            return;
        }
        if (!this.mDelayTouchFeedback) {
            enterHardware();
            return;
        }
        if (!this.mRunningAnimations.isEmpty()) {
            if (this.mVisible) {
                enterHardware();
            }
        } else {
            this.mHandler.removeCallbacksAndMessages(null);
            Handler handler = this.mHandler;
            KeyButtonRipple$$ExternalSyntheticLambda0 keyButtonRipple$$ExternalSyntheticLambda0 = new KeyButtonRipple$$ExternalSyntheticLambda0(0);
            keyButtonRipple$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.postDelayed(keyButtonRipple$$ExternalSyntheticLambda0, this.mTapTimeoutMillis);
        }
    }

    private void setPressedSoftware(boolean z) {
        if (!z) {
            exitSoftware();
            return;
        }
        if (!this.mDelayTouchFeedback) {
            enterSoftware();
            return;
        }
        if (!this.mRunningAnimations.isEmpty()) {
            if (this.mVisible) {
                enterSoftware();
            }
        } else {
            this.mHandler.removeCallbacksAndMessages(null);
            Handler handler = this.mHandler;
            KeyButtonRipple$$ExternalSyntheticLambda0 keyButtonRipple$$ExternalSyntheticLambda0 = new KeyButtonRipple$$ExternalSyntheticLambda0(1);
            keyButtonRipple$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.postDelayed(keyButtonRipple$$ExternalSyntheticLambda0, this.mTapTimeoutMillis);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = !this.mDisableHardwareDraw && canvas.isHardwareAccelerated();
        this.mSupportHardware = z;
        Type type = Type.ROUNDED_RECT;
        if (z) {
            RecordingCanvas recordingCanvas = (RecordingCanvas) canvas;
            if (this.mDrawingHardwareGlow) {
                if (this.mType == type) {
                    recordingCanvas.drawRoundRect(this.mLeftProp, this.mTopProp, this.mRightProp, this.mBottomProp, this.mRxProp, this.mRyProp, this.mPaintProp);
                } else {
                    recordingCanvas.drawCircle(CanvasProperty.createFloat(getBounds().width() / 2), CanvasProperty.createFloat(getBounds().height() / 2), CanvasProperty.createFloat((Math.min(getBounds().width(), getBounds().height()) * 1.0f) / 2.0f), this.mPaintProp);
                }
            }
        } else if (this.mGlowAlpha > 0.0f) {
            Paint ripplePaint = getRipplePaint();
            ripplePaint.setAlpha((int) (this.mGlowAlpha * 255.0f));
            float fWidth = getBounds().width();
            float fHeight = getBounds().height();
            boolean z2 = fWidth > fHeight;
            float rippleSize = getRippleSize() * this.mGlowScale * 0.5f;
            float f = fWidth * 0.5f;
            float f2 = fHeight * 0.5f;
            float f3 = z2 ? rippleSize : f;
            if (z2) {
                rippleSize = f2;
            }
            float f4 = z2 ? f2 : f;
            if (this.mType != type) {
                canvas.save();
                canvas.translate(f, f2);
                float fMin = Math.min(f3, rippleSize);
                float f5 = -fMin;
                canvas.drawOval(f5, f5, fMin, fMin, ripplePaint);
                canvas.restore();
            } else if (this.mIsFoldOpenLayout) {
                canvas.drawRoundRect(Math.max(f - f3, 0.0f), f2 - rippleSize, Math.min(f + f3, fWidth), f2 + rippleSize, f4, f4, ripplePaint);
            } else {
                canvas.drawRoundRect(f - f3, f2 - rippleSize, f + f3, f2 + rippleSize, f4, f4, ripplePaint);
            }
        }
        if (this.mPressed || this.mVisible || this.mOnInvisibleRunnable == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(this.mOnInvisibleRunnable);
        this.mOnInvisibleRunnable = null;
    }

    public final void endAnimations(String str, boolean z) {
        if (Trace.isEnabled()) {
            Trace.instant(4096L, KeyguardLogger$$ExternalSyntheticOutline0.m("KeyButtonRipple.endAnim: reason=", str, " cancel=", z));
        }
        int i = 0;
        this.mVisible = false;
        this.mTmpArray.addAll(this.mRunningAnimations);
        int size = this.mTmpArray.size();
        while (true) {
            ArrayList arrayList = this.mTmpArray;
            if (i >= size) {
                arrayList.clear();
                this.mRunningAnimations.clear();
                this.mHandler.removeCallbacksAndMessages(null);
                return;
            } else {
                Animator animator = (Animator) arrayList.get(i);
                if (z) {
                    animator.cancel();
                } else {
                    animator.end();
                }
                i++;
            }
        }
    }

    public final void enterHardware() {
        endAnimations("enterHardware", true);
        this.mVisible = true;
        this.mDrawingHardwareGlow = true;
        setExtendStart(CanvasProperty.createFloat(getExtendSize() / 2));
        RenderNodeAnimator renderNodeAnimator = new RenderNodeAnimator(getExtendStart(), (getExtendSize() / 2) - ((getRippleSize() * 1.35f) / 2.0f));
        renderNodeAnimator.setDuration(350L);
        renderNodeAnimator.setInterpolator(this.mInterpolator);
        renderNodeAnimator.addListener(this.mAnimatorListener);
        renderNodeAnimator.setTarget(this.mTargetView);
        setExtendEnd(CanvasProperty.createFloat(getExtendSize() / 2));
        RenderNodeAnimator renderNodeAnimator2 = new RenderNodeAnimator(getExtendEnd(), Cam$$ExternalSyntheticOutline0.m$1(getRippleSize(), 1.35f, 2.0f, getExtendSize() / 2));
        renderNodeAnimator2.setDuration(350L);
        renderNodeAnimator2.setInterpolator(this.mInterpolator);
        renderNodeAnimator2.addListener(this.mAnimatorListener);
        renderNodeAnimator2.addListener(this.mEnterHwTraceAnimator);
        renderNodeAnimator2.setTarget(this.mTargetView);
        if (isHorizontal()) {
            this.mTopProp = CanvasProperty.createFloat(0.0f);
            this.mBottomProp = CanvasProperty.createFloat(getBounds().height());
            this.mRxProp = CanvasProperty.createFloat(getBounds().height() / 2);
            this.mRyProp = CanvasProperty.createFloat(getBounds().height() / 2);
        } else {
            this.mLeftProp = CanvasProperty.createFloat(0.0f);
            this.mRightProp = CanvasProperty.createFloat(getBounds().width());
            this.mRxProp = CanvasProperty.createFloat(getBounds().width() / 2);
            this.mRyProp = CanvasProperty.createFloat(getBounds().width() / 2);
        }
        this.mGlowScale = 1.35f;
        this.mGlowAlpha = getMaxGlowAlpha();
        Paint ripplePaint = getRipplePaint();
        this.mRipplePaint = ripplePaint;
        ripplePaint.setAlpha((int) (this.mGlowAlpha * 255.0f));
        this.mPaintProp = CanvasProperty.createPaint(this.mRipplePaint);
        renderNodeAnimator.start();
        renderNodeAnimator2.start();
        this.mRunningAnimations.add(renderNodeAnimator);
        this.mRunningAnimations.add(renderNodeAnimator2);
        invalidateSelf();
        if (!this.mDelayTouchFeedback || this.mPressed) {
            return;
        }
        exitHardware();
    }

    public final void enterSoftware() {
        endAnimations("enterSoftware", true);
        this.mVisible = true;
        this.mGlowAlpha = getMaxGlowAlpha();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "glowScale", 0.0f, 1.35f);
        objectAnimatorOfFloat.setInterpolator(this.mInterpolator);
        objectAnimatorOfFloat.setDuration(350L);
        objectAnimatorOfFloat.addListener(this.mAnimatorListener);
        objectAnimatorOfFloat.start();
        this.mRunningAnimations.add(objectAnimatorOfFloat);
        if (!this.mDelayTouchFeedback || this.mPressed) {
            return;
        }
        exitSoftware();
    }

    public final void exitHardware() {
        this.mPaintProp = CanvasProperty.createPaint(getRipplePaint());
        RenderNodeAnimator renderNodeAnimator = new RenderNodeAnimator(this.mPaintProp, 1, 0.0f);
        renderNodeAnimator.setDuration(getFadeDuration());
        renderNodeAnimator.setInterpolator(ALPHA_OUT_INTERPOLATOR);
        renderNodeAnimator.addListener(this.mAnimatorListener);
        renderNodeAnimator.addListener(this.mExitHwTraceAnimator);
        renderNodeAnimator.setTarget(this.mTargetView);
        renderNodeAnimator.start();
        this.mRunningAnimations.add(renderNodeAnimator);
        invalidateSelf();
    }

    public final void exitSoftware() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "glowAlpha", this.mGlowAlpha, 0.0f);
        objectAnimatorOfFloat.setInterpolator(ALPHA_OUT_INTERPOLATOR);
        objectAnimatorOfFloat.setDuration(getFadeDuration());
        objectAnimatorOfFloat.addListener(this.mAnimatorListener);
        objectAnimatorOfFloat.start();
        this.mRunningAnimations.add(objectAnimatorOfFloat);
    }

    @Keep
    public float getGlowAlpha() {
        return this.mGlowAlpha;
    }

    @Keep
    public float getGlowScale() {
        return this.mGlowScale;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean hasFocusStateSpecified() {
        return true;
    }

    public final boolean isHorizontal() {
        return getBounds().width() > getBounds().height();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        endAnimations("jumpToCurrentState", false);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        int i = 0;
        while (true) {
            if (i >= iArr.length) {
                z = false;
                break;
            }
            if (iArr[i] == 16842919) {
                z = true;
                break;
            }
            i++;
        }
        if (z == this.mPressed) {
            return false;
        }
        setPressed(z);
        this.mPressed = z;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void setDarkIntensity(float f) {
        this.mDark = f >= 0.5f;
    }

    public void setDelayTouchFeedback(boolean z) {
        this.mDelayTouchFeedback = z;
    }

    public void setDisableHardwareDraw(boolean z) {
        this.mDisableHardwareDraw = z;
    }

    @Keep
    public void setGlowAlpha(float f) {
        this.mGlowAlpha = f;
        invalidateSelf();
    }

    @Keep
    public void setGlowScale(float f) {
        this.mGlowScale = f;
        invalidateSelf();
    }

    public void setIsFoldOpenLayout(Boolean bool) {
        this.mIsFoldOpenLayout = bool.booleanValue();
    }

    public void setOnInvisibleRunnable(Runnable runnable) {
        this.mOnInvisibleRunnable = runnable;
    }

    public void setType(Type type) {
        this.mType = type;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (visible) {
            jumpToCurrentState();
        }
        return visible;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.navigationbar.KeyButtonRipple$1, reason: invalid class name */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId = 0;
        public final Object this$0;

        public AnonymousClass1(KeyButtonRipple keyButtonRipple) {
            this.this$0 = keyButtonRipple;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 1:
                    if (Trace.isEnabled()) {
                        Trace.instant(4096L, "KeyButtonRipple.cancel." + ((String) this.this$0));
                        break;
                    }
                    break;
                default:
                    super.onAnimationCancel(animator);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    ((KeyButtonRipple) this.this$0).mRunningAnimations.remove(animator);
                    if (((KeyButtonRipple) this.this$0).mRunningAnimations.isEmpty()) {
                        KeyButtonRipple keyButtonRipple = (KeyButtonRipple) this.this$0;
                        if (!keyButtonRipple.mPressed) {
                            keyButtonRipple.mVisible = false;
                            keyButtonRipple.mDrawingHardwareGlow = false;
                            keyButtonRipple.invalidateSelf();
                            break;
                        }
                    }
                    break;
                default:
                    if (Trace.isEnabled()) {
                        Trace.instant(4096L, "KeyButtonRipple.end." + ((String) this.this$0));
                        break;
                    }
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 1:
                    if (Trace.isEnabled()) {
                        Trace.instant(4096L, "KeyButtonRipple.start." + ((String) this.this$0));
                        break;
                    }
                    break;
                default:
                    super.onAnimationStart(animator);
                    break;
            }
        }

        public AnonymousClass1(String str) {
            this.this$0 = str;
        }
    }
}
