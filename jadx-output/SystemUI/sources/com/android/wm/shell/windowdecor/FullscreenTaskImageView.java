package com.android.wm.shell.windowdecor;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.SystemProperties;
import android.util.AttributeSet;
import android.util.Slog;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.FloatValueHolder;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.fullscreen.OplusFlexibleWindowAnimationUtils;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.splitscreen.DividerUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class FullscreenTaskImageView extends ImageView implements ViewTreeObserver.OnComputeInternalInsetsListener {
    private static final float ANIMATION_STEP = 0.2f;
    private static final long AUTO_HIDE_DELAY_MS = 5000;
    private static final float MAX_STROKE_WIDTH = 6.0f;
    private static final float MIN_STROKE_WIDTH = 4.0f;
    public static final int POSITION_LEFT = 0;
    public static final int POSITION_RIGHT = 1;
    private static final String TAG = "FullscreenTaskImageView";
    private Runnable mAnimationRunnable;
    private final Runnable mAutoHideRunnable;
    private float mCurrentLeftAlpha;
    private int mCurrentPosition;
    private float mCurrentRightAlpha;
    private float mCurrentStrokeWidth;
    private boolean mIsAutoHidden;
    private boolean mIsPressed;
    private boolean mIsStrokeWidthAnimating;
    private SpringAnimation mLeftAlphaSpringAnimation;
    private Paint mPaint;
    private RectF mRectF;
    private SpringAnimation mRightAlphaSpringAnimation;
    private Region mTouchableRegion;
    public static final boolean DEBUG_PANIC = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final boolean isTablet = FlexibleUtils.isTabletDevice();
    private static final boolean isFold = FlexibleUtils.isFoldDevice();
    private static final boolean mIsMiniSwitchToFullscreen = OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.mini_window_switch_to_fullscreen");

    public FullscreenTaskImageView(Context context) {
        super(context);
        this.mCurrentPosition = 1;
        this.mCurrentStrokeWidth = MIN_STROKE_WIDTH;
        this.mIsStrokeWidthAnimating = false;
        FullscreenTaskImageView$$ExternalSyntheticLambda0 fullscreenTaskImageView$$ExternalSyntheticLambda0 = new FullscreenTaskImageView$$ExternalSyntheticLambda0();
        fullscreenTaskImageView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAutoHideRunnable = fullscreenTaskImageView$$ExternalSyntheticLambda0;
        this.mIsPressed = false;
        this.mIsAutoHidden = false;
        this.mCurrentLeftAlpha = 0.0f;
        this.mCurrentRightAlpha = 0.0f;
        init();
    }

    private void cancelAllAnimations() {
        SpringAnimation springAnimation = this.mLeftAlphaSpringAnimation;
        if (springAnimation != null && springAnimation.isRunning()) {
            this.mLeftAlphaSpringAnimation.cancel();
        }
        SpringAnimation springAnimation2 = this.mRightAlphaSpringAnimation;
        if (springAnimation2 != null && springAnimation2.isRunning()) {
            this.mRightAlphaSpringAnimation.cancel();
        }
        Runnable runnable = this.mAnimationRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.mAnimationRunnable = null;
        }
        this.mIsStrokeWidthAnimating = false;
        this.mIsAutoHidden = false;
        removeCallbacks(this.mAutoHideRunnable);
    }

    private float computeAngle(int i) {
        if (i <= 12) {
            return 90.0f;
        }
        if (i > 50) {
            return 40.0f;
        }
        float f = 90.0f - ((((i * 2) - 24) * 25) / 32.0f);
        if (i >= 10 && i < 20) {
            f -= 17.5f;
        }
        if (i >= 20 && i < 30) {
            f -= 14.0f;
        }
        if (i >= 30 && i < 40) {
            f -= 10.5f;
        }
        return (i < 40 || i >= 50) ? f : f - 7.0f;
    }

    private void init() {
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setStrokeWidth(10.0f);
        this.mRectF = new RectF();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        this.mIsAutoHidden = true;
        if (FullScreenCornerGuideTipManager.getsInstance().getTipsShowingState()) {
            Slog.d(TAG, "Full screen guide tips is showing, no need to hide corder indicator.");
        } else {
            setAlphaByAnimation(0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLeftAlphaByAnimation$2(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        if (f <= 0.0f || this.mIsPressed) {
            return;
        }
        removeCallbacks(this.mAutoHideRunnable);
        postDelayed(this.mAutoHideRunnable, AUTO_HIDE_DELAY_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setRightAlphaByAnimation$1(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        if (f <= 0.0f || this.mIsPressed) {
            return;
        }
        removeCallbacks(this.mAutoHideRunnable);
        postDelayed(this.mAutoHideRunnable, AUTO_HIDE_DELAY_MS);
    }

    private void setLeftAlphaByAnimation(float f) {
        if (this.mCurrentLeftAlpha == f) {
            return;
        }
        Slog.d(TAG, "setLeftAlphaByAnimation: " + f);
        if (mIsMiniSwitchToFullscreen && (isTablet || isFold)) {
            SpringAnimation springAnimation = this.mLeftAlphaSpringAnimation;
            if (springAnimation != null) {
                springAnimation.cancel();
                this.mLeftAlphaSpringAnimation = null;
            }
            this.mCurrentLeftAlpha = f;
            invalidate();
            removeCallbacks(this.mAutoHideRunnable);
            if (f > 0.0f && !this.mIsPressed) {
                postDelayed(this.mAutoHideRunnable, AUTO_HIDE_DELAY_MS);
            }
            Slog.d(TAG, "the FullscreenTaskImageView LeftAlphaAnimation is removed!");
            return;
        }
        SpringAnimation springAnimation2 = this.mLeftAlphaSpringAnimation;
        if (springAnimation2 != null) {
            if (springAnimation2.isRunning()) {
                Slog.d(TAG, "leftAnimateToFinalPosition: " + f);
                this.mLeftAlphaSpringAnimation.animateToFinalPosition(f);
                return;
            }
            Slog.d(TAG, "restart left animation: " + f);
            SpringForce spring = this.mLeftAlphaSpringAnimation.getSpring();
            if (spring != null) {
                spring.setFinalPosition(f);
            }
            this.mLeftAlphaSpringAnimation.setStartValue(this.mCurrentLeftAlpha);
            this.mLeftAlphaSpringAnimation.start();
            return;
        }
        Slog.d(TAG, "new left animate: " + f);
        this.mLeftAlphaSpringAnimation = new SpringAnimation(new FloatValueHolder(this.mCurrentLeftAlpha));
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(FlexibleUtils.getStiffnessFromResponse(0.3f)).setDampingRatio(FlexibleUtils.getDampingRatioFromBounce(0.0f)).setFinalPosition(f);
        this.mLeftAlphaSpringAnimation.setMinimumVisibleChange(0.002f);
        this.mLeftAlphaSpringAnimation.setSpring(springForce);
        this.mLeftAlphaSpringAnimation.addUpdateListener(new DynamicAnimation.OnAnimationUpdateListener() { // from class: com.android.wm.shell.windowdecor.FullscreenTaskImageView.2
            public void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f2, float f3) {
                FullscreenTaskImageView.this.mCurrentLeftAlpha = f2;
                FullscreenTaskImageView.this.invalidate();
            }
        });
        SpringAnimation springAnimation3 = this.mLeftAlphaSpringAnimation;
        FullscreenTaskImageView$$ExternalSyntheticLambda1 fullscreenTaskImageView$$ExternalSyntheticLambda1 = new FullscreenTaskImageView$$ExternalSyntheticLambda1(0);
        fullscreenTaskImageView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        springAnimation3.addEndListener(fullscreenTaskImageView$$ExternalSyntheticLambda1);
        this.mLeftAlphaSpringAnimation.start();
    }

    private void setRightAlphaByAnimation(float f) {
        if (this.mCurrentRightAlpha == f) {
            return;
        }
        Slog.d(TAG, "setRightAlphaByAnimation: " + f);
        if (mIsMiniSwitchToFullscreen && (isTablet || isFold)) {
            SpringAnimation springAnimation = this.mRightAlphaSpringAnimation;
            if (springAnimation != null) {
                springAnimation.cancel();
                this.mRightAlphaSpringAnimation = null;
            }
            this.mCurrentRightAlpha = f;
            invalidate();
            removeCallbacks(this.mAutoHideRunnable);
            if (f > 0.0f && !this.mIsPressed) {
                postDelayed(this.mAutoHideRunnable, AUTO_HIDE_DELAY_MS);
            }
            Slog.d(TAG, "the FullscreenTaskImageView RightAlphaAnimation is removed!");
            return;
        }
        SpringAnimation springAnimation2 = this.mRightAlphaSpringAnimation;
        if (springAnimation2 != null) {
            if (springAnimation2.isRunning()) {
                Slog.d(TAG, "rightAnimateToFinalPosition: " + f);
                this.mRightAlphaSpringAnimation.animateToFinalPosition(f);
                return;
            }
            Slog.d(TAG, "restart right animation: " + f);
            SpringForce spring = this.mRightAlphaSpringAnimation.getSpring();
            if (spring != null) {
                spring.setFinalPosition(f);
            }
            this.mRightAlphaSpringAnimation.setStartValue(this.mCurrentRightAlpha);
            this.mRightAlphaSpringAnimation.start();
            return;
        }
        Slog.d(TAG, "new right animate: " + f);
        this.mRightAlphaSpringAnimation = new SpringAnimation(new FloatValueHolder(this.mCurrentRightAlpha));
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(FlexibleUtils.getStiffnessFromResponse(0.3f)).setDampingRatio(FlexibleUtils.getDampingRatioFromBounce(0.0f)).setFinalPosition(f);
        this.mRightAlphaSpringAnimation.setMinimumVisibleChange(0.002f);
        this.mRightAlphaSpringAnimation.setSpring(springForce);
        this.mRightAlphaSpringAnimation.addUpdateListener(new DynamicAnimation.OnAnimationUpdateListener() { // from class: com.android.wm.shell.windowdecor.FullscreenTaskImageView.1
            public void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f2, float f3) {
                FullscreenTaskImageView.this.mCurrentRightAlpha = f2;
                FullscreenTaskImageView.this.invalidate();
            }
        });
        SpringAnimation springAnimation3 = this.mRightAlphaSpringAnimation;
        FullscreenTaskImageView$$ExternalSyntheticLambda1 fullscreenTaskImageView$$ExternalSyntheticLambda1 = new FullscreenTaskImageView$$ExternalSyntheticLambda1(1);
        fullscreenTaskImageView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        springAnimation3.addEndListener(fullscreenTaskImageView$$ExternalSyntheticLambda1);
        this.mRightAlphaSpringAnimation.start();
    }

    private void startStrokeWidthAnimation(final boolean z) {
        Runnable runnable = this.mAnimationRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        this.mIsStrokeWidthAnimating = true;
        Runnable runnable2 = new Runnable() { // from class: com.android.wm.shell.windowdecor.FullscreenTaskImageView.3
            @Override // java.lang.Runnable
            public void run() {
                boolean z2 = z;
                FullscreenTaskImageView fullscreenTaskImageView = FullscreenTaskImageView.this;
                if (z2) {
                    fullscreenTaskImageView.mCurrentStrokeWidth += 0.2f;
                    if (FullscreenTaskImageView.this.mCurrentStrokeWidth >= FullscreenTaskImageView.MAX_STROKE_WIDTH) {
                        FullscreenTaskImageView.this.mCurrentStrokeWidth = FullscreenTaskImageView.MAX_STROKE_WIDTH;
                        FullscreenTaskImageView.this.mIsStrokeWidthAnimating = false;
                    }
                } else {
                    fullscreenTaskImageView.mCurrentStrokeWidth -= 0.2f;
                    if (FullscreenTaskImageView.this.mCurrentStrokeWidth <= FullscreenTaskImageView.MIN_STROKE_WIDTH) {
                        FullscreenTaskImageView.this.mCurrentStrokeWidth = FullscreenTaskImageView.MIN_STROKE_WIDTH;
                        FullscreenTaskImageView.this.mIsStrokeWidthAnimating = false;
                    }
                }
                FullscreenTaskImageView.this.invalidate();
                if (FullscreenTaskImageView.this.mIsStrokeWidthAnimating) {
                    FullscreenTaskImageView.this.postDelayed(this, 16L);
                }
            }
        };
        this.mAnimationRunnable = runnable2;
        post(runnable2);
    }

    private void updateTouchableRegion() {
        this.mTouchableRegion.setEmpty();
        int width = getDisplay().getWidth();
        int height = getDisplay().getHeight();
        int iDpToPx = OplusFlexibleWindowAnimationUtils.dpToPx(32.0f, ((ImageView) this).mContext.getResources());
        int iDpToPx2 = OplusFlexibleWindowAnimationUtils.dpToPx(22.0f, ((ImageView) this).mContext.getResources());
        int iDpToPx3 = OplusFlexibleWindowAnimationUtils.dpToPx(24.0f, ((ImageView) this).mContext.getResources());
        int i = height - iDpToPx;
        Rect rect = new Rect(0, i, iDpToPx3, height);
        int i2 = height - iDpToPx2;
        Rect rect2 = new Rect(0, i2, iDpToPx, height);
        Rect rect3 = new Rect(width - iDpToPx3, i, width, height);
        Rect rect4 = new Rect(width - iDpToPx, i2, width, height);
        if (getVisibility() != 8) {
            this.mTouchableRegion.union(rect);
            this.mTouchableRegion.union(rect2);
            this.mTouchableRegion.union(rect3);
            this.mTouchableRegion.union(rect4);
        }
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(iDpToPx, "Updating drag touchable length=", " region=");
        sbM.append(this.mTouchableRegion);
        Slog.d(TAG, sbM.toString());
        requestApplyInsets();
    }

    public int getCornerRadius() {
        Resources resources = ((ImageView) this).mContext.getResources();
        int[] iArr = DividerUtils.HOME_AND_RECENTS;
        return OplusFlexibleWindowAnimationUtils.dpToPx(Math.max(((int) (displayCornerRadius / resources.getDisplayMetrics().density)) - 8, 12), ((ImageView) this).mContext.getResources());
    }

    public int getPosition() {
        return this.mCurrentPosition;
    }

    public boolean handleTouchEvent(MotionEvent motionEvent) {
        this.mIsAutoHidden = false;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (((int) motionEvent.getRawX()) < getDisplay().getWidth() / 2) {
                setPosition(0);
            } else {
                setPosition(1);
            }
            setPressed(true);
            invalidate();
            removeCallbacks(this.mAutoHideRunnable);
        } else if (actionMasked == 3 || actionMasked == 1) {
            setPressed(false);
            invalidate();
            postDelayed(this.mAutoHideRunnable, AUTO_HIDE_DELAY_MS);
        }
        return true;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mTouchableRegion = Region.obtain();
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
    }

    public void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        internalInsetsInfo.touchableRegion.set(this.mTouchableRegion);
        internalInsetsInfo.setTouchableInsets(3);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
        this.mTouchableRegion.recycle();
        cancelAllAnimations();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        Resources resources = ((ImageView) this).mContext.getResources();
        int[] iArr = DividerUtils.HOME_AND_RECENTS;
        int displayCornerRadius = (int) (OplusFlexibleWindowAnimationUtils.getDisplayCornerRadius(((ImageView) this).mContext.getDisplay()) / resources.getDisplayMetrics().density);
        int iMax = Math.max(displayCornerRadius - 8, 12);
        int color = Color.parseColor("#FF666666");
        if (getImageTintList() != null) {
            color = getImageTintList().getColorForState(getDrawableState(), color);
        }
        float fComputeAngle = computeAngle(iMax);
        float f = this.mCurrentStrokeWidth;
        if (DEBUG_PANIC) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onDraw hw = ", displayCornerRadius, iMax, " corner =", " angle = ");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, fComputeAngle, " strokeWidth = ", f, " temp = 8 color = ");
            sbM.append(color);
            sbM.append(" mCurrentRightAlpha = ");
            sbM.append(this.mCurrentRightAlpha);
            sbM.append(" mCurrentLeftAlpha = ");
            sbM.append(this.mCurrentLeftAlpha);
            sbM.append(" mCurrentPosition = ");
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mCurrentPosition, TAG, sbM);
        }
        Paint paint = this.mPaint;
        int i = this.mCurrentPosition;
        float f2 = MIN_STROKE_WIDTH;
        paint.setStrokeWidth(OplusFlexibleWindowAnimationUtils.dpToPx(i == 0 ? this.mCurrentStrokeWidth : 4.0f, ((ImageView) this).mContext.getResources()));
        Paint paint2 = this.mPaint;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.mPaint.setColor(color);
        this.mPaint.setAlpha((int) (this.mCurrentLeftAlpha * 255.0f));
        Paint paint3 = this.mPaint;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        float f3 = (iMax * 2) + 8;
        this.mRectF.set(OplusFlexibleWindowAnimationUtils.dpToPx(8.0f, ((ImageView) this).mContext.getResources()), height - OplusFlexibleWindowAnimationUtils.dpToPx(f3, ((ImageView) this).mContext.getResources()), OplusFlexibleWindowAnimationUtils.dpToPx(f3, ((ImageView) this).mContext.getResources()), height - OplusFlexibleWindowAnimationUtils.dpToPx(8.0f, ((ImageView) this).mContext.getResources()));
        float f4 = (90.0f - fComputeAngle) / 2.0f;
        canvas.drawArc(this.mRectF, f4 + 90.0f, fComputeAngle, false, this.mPaint);
        Paint paint4 = this.mPaint;
        if (this.mCurrentPosition == 1) {
            f2 = this.mCurrentStrokeWidth;
        }
        paint4.setStrokeWidth(OplusFlexibleWindowAnimationUtils.dpToPx(f2, ((ImageView) this).mContext.getResources()));
        this.mPaint.setStyle(style);
        this.mPaint.setColor(color);
        this.mPaint.setAlpha((int) (this.mCurrentRightAlpha * 255.0f));
        this.mPaint.setStrokeCap(cap);
        this.mRectF.set(width - OplusFlexibleWindowAnimationUtils.dpToPx(f3, ((ImageView) this).mContext.getResources()), height - OplusFlexibleWindowAnimationUtils.dpToPx(f3, ((ImageView) this).mContext.getResources()), width - OplusFlexibleWindowAnimationUtils.dpToPx(8.0f, ((ImageView) this).mContext.getResources()), height - OplusFlexibleWindowAnimationUtils.dpToPx(8.0f, ((ImageView) this).mContext.getResources()));
        canvas.drawArc(this.mRectF, f4, fComputeAngle, false, this.mPaint);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateTouchableRegion();
    }

    public void postSetAlphaByAnimation() {
        post(this.mAutoHideRunnable);
    }

    public void setAlphaByAnimation(float f) {
        if (!this.mIsAutoHidden || f <= 0.0f) {
            setAlphaByAnimation(f, this.mCurrentPosition);
        } else if (DEBUG_PANIC) {
            Slog.d(TAG, "setAlphaByAnimation: ignored because auto hidden");
        }
    }

    public void setPosition(int i) {
        if (FullScreenCornerGuideTipManager.getsInstance().isCoePlaying()) {
            if (DEBUG_PANIC) {
                Slog.d(TAG, "setPosition: ignored by corner guide");
            }
        } else {
            setLeftAlphaByAnimation(i == 0 ? 1.0f : 0.0f);
            setRightAlphaByAnimation(i == 1 ? 1.0f : 0.0f);
            this.mCurrentPosition = i;
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.mIsPressed = z;
        startStrokeWidthAnimation(z);
    }

    private void setAlphaByAnimation(float f, int i) {
        if (i == 0) {
            setLeftAlphaByAnimation(f);
        } else if (i == 1) {
            setRightAlphaByAnimation(f);
        }
    }

    public FullscreenTaskImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCurrentPosition = 1;
        this.mCurrentStrokeWidth = MIN_STROKE_WIDTH;
        this.mIsStrokeWidthAnimating = false;
        FullscreenTaskImageView$$ExternalSyntheticLambda0 fullscreenTaskImageView$$ExternalSyntheticLambda0 = new FullscreenTaskImageView$$ExternalSyntheticLambda0();
        fullscreenTaskImageView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAutoHideRunnable = fullscreenTaskImageView$$ExternalSyntheticLambda0;
        this.mIsPressed = false;
        this.mIsAutoHidden = false;
        this.mCurrentLeftAlpha = 0.0f;
        this.mCurrentRightAlpha = 0.0f;
        init();
    }

    public FullscreenTaskImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCurrentPosition = 1;
        this.mCurrentStrokeWidth = MIN_STROKE_WIDTH;
        this.mIsStrokeWidthAnimating = false;
        FullscreenTaskImageView$$ExternalSyntheticLambda0 fullscreenTaskImageView$$ExternalSyntheticLambda0 = new FullscreenTaskImageView$$ExternalSyntheticLambda0();
        fullscreenTaskImageView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAutoHideRunnable = fullscreenTaskImageView$$ExternalSyntheticLambda0;
        this.mIsPressed = false;
        this.mIsAutoHidden = false;
        this.mCurrentLeftAlpha = 0.0f;
        this.mCurrentRightAlpha = 0.0f;
        init();
    }

    public FullscreenTaskImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mCurrentPosition = 1;
        this.mCurrentStrokeWidth = MIN_STROKE_WIDTH;
        this.mIsStrokeWidthAnimating = false;
        FullscreenTaskImageView$$ExternalSyntheticLambda0 fullscreenTaskImageView$$ExternalSyntheticLambda0 = new FullscreenTaskImageView$$ExternalSyntheticLambda0();
        fullscreenTaskImageView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAutoHideRunnable = fullscreenTaskImageView$$ExternalSyntheticLambda0;
        this.mIsPressed = false;
        this.mIsAutoHidden = false;
        this.mCurrentLeftAlpha = 0.0f;
        this.mCurrentRightAlpha = 0.0f;
    }
}
