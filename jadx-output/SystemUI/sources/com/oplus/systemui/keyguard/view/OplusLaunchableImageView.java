package com.oplus.systemui.keyguard.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CanvasProperty;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.RenderNodeAnimator;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.view.LaunchableImageView;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.helper.ColorChangeCallback;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.oplus.systemui.R$styleable;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusLaunchableImageView extends LaunchableImageView implements ColorChangeCallback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "LaunchableImageView";
    private final Lazy circleExtendRadiusInLaunching$delegate;
    public float dragAbsTranslation;
    private ValueAnimator mAlphaAnimator;
    private final AnimatorListenerAdapter mAlphaEndListener;
    public int mCenterX;
    public int mCenterY;
    public float mCircleAlpha;
    private ValueAnimator mCircleAnimator;
    public int mCircleColor;
    private final AnimatorListenerAdapter mCircleEndListener;
    private Paint mCirclePaint;
    public float mCircleRadius;
    public float mCircleStartRadius;
    public float mCircleStartValue;
    public boolean mCircleWillBeHidden;
    private final AnimatorListenerAdapter mClipEndListener;
    private ArgbEvaluator mColorInterpolator;
    public int mDarkIconColor;
    public boolean mFinishing;
    private FlingAnimationUtils mFlingAnimationUtils;
    private CanvasProperty<Float> mHwCenterX;
    private CanvasProperty<Float> mHwCenterY;
    private CanvasProperty<Paint> mHwCirclePaint;
    private CanvasProperty<Float> mHwCircleRadius;
    public float mImageScale;
    public final boolean mIsLeft;
    public float mMaxCircleSize;
    public final int mMinBackgroundRadius;
    public int mNormalColor;
    private Animator mPreviewClipper;
    private View mPreviewView;
    public boolean mResetCircle;
    public final float mRestingAlpha;
    private RenderNodeAnimator mRtCircleAnimator;
    private ValueAnimator mScaleAnimator;
    private final AnimatorListenerAdapter mScaleEndListener;
    public boolean mSupportHardware;
    private Paint paint;
    private Path path;
    private RectF rectF;
    private TransitionAnimator.State state;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.view.OplusLaunchableImageView$getAnimatorToRadius$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ OplusLaunchableImageView this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.mCircleRadius = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.this$0.updateIconColor();
            this.this$0.invalidate();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.view.OplusLaunchableImageView$setCircleRadius$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class C20791 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ OplusLaunchableImageView this$0;

        public /* synthetic */ C20791(OplusLaunchableImageView oplusLaunchableImageView, int i) {
            this.$r8$classId = i;
            this.this$0 = oplusLaunchableImageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    View mPreviewView = this.this$0.getMPreviewView();
                    if (mPreviewView != null) {
                        mPreviewView.setVisibility(4);
                        break;
                    }
                    break;
                case 1:
                    this.this$0.mAlphaAnimator = null;
                    break;
                case 2:
                    this.this$0.mCircleAnimator = null;
                    break;
                case 3:
                    this.this$0.mPreviewClipper = null;
                    break;
                default:
                    this.this$0.mScaleAnimator = null;
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.view.OplusLaunchableImageView$setImageAlpha$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C20801 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ Drawable $background;
        public /* synthetic */ OplusLaunchableImageView this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            Drawable drawable = this.$background;
            if (drawable != null) {
                drawable.mutate().setAlpha(iIntValue);
            }
            this.this$0.setImageAlpha(iIntValue);
        }
    }

    public OplusLaunchableImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mImageScale = 1.0f;
        this.mCircleAlpha = 1.0f;
        this.mRestingAlpha = 1.0f;
        OplusLaunchableImageView$$ExternalSyntheticLambda0 oplusLaunchableImageView$$ExternalSyntheticLambda0 = new OplusLaunchableImageView$$ExternalSyntheticLambda0();
        oplusLaunchableImageView$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this.circleExtendRadiusInLaunching$delegate = LazyKt__LazyJVMKt.lazy(oplusLaunchableImageView$$ExternalSyntheticLambda0);
        this.path = new Path();
        this.rectF = new RectF();
        this.paint = new Paint();
        this.mAlphaEndListener = new C20791(this, 1);
        this.mScaleEndListener = new C20791(this, 4);
        this.mClipEndListener = new C20791(this, 3);
        this.mCircleEndListener = new C20791(this, 2);
        Paint paint = new Paint();
        this.mCirclePaint = paint;
        paint.setAntiAlias(true);
        this.mCircleColor = -1;
        Paint paint2 = this.mCirclePaint;
        if (paint2 != null) {
            paint2.setColor(-1);
        }
        this.mNormalColor = -1;
        this.mDarkIconColor = -16777216;
        this.mMinBackgroundRadius = context.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_min_background_radius);
        this.mColorInterpolator = new ArgbEvaluator();
        this.mFlingAnimationUtils = new FlingAnimationUtils(context.getResources().getDisplayMetrics(), 0.3f);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(this.mCircleColor, "LaunchableImageView-->", "SystemUi--Keyguard", FloatList$$ExternalSyntheticOutline0.m("init mNormalColor ", this.mNormalColor, this.mDarkIconColor, " mDarkIconColor ", " mCircleColor "));
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CustomKeyguardAffordanceView);
        this.mIsLeft = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void cancelAnimator(Animator animator) {
        if (animator != null) {
            animator.cancel();
        }
    }

    private final int getCircleExtendRadiusInLaunching() {
        return ((Number) this.circleExtendRadiusInLaunching$delegate.getValue()).intValue();
    }

    private final float getMaxCircleSize() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        float width = getRootView().getWidth();
        float f = iArr[0] + this.mCenterX;
        float f2 = width - f;
        if (f2 >= f) {
            f = f2;
        }
        return (float) Math.hypot(f, iArr[1] + this.mCenterY);
    }

    public final void finishAnimation(float f, final Runnable runnable, final Runnable runnable2, final boolean z) {
        ValueAnimator animatorToRadius;
        cancelAnimator(this.mCircleAnimator);
        cancelAnimator(this.mRtCircleAnimator);
        cancelAnimator(this.mPreviewClipper);
        this.mFinishing = true;
        this.mResetCircle = false;
        this.mCircleStartRadius = this.mCircleRadius;
        final float maxCircleSize = getMaxCircleSize();
        if (this.mSupportHardware) {
            this.mHwCenterX = CanvasProperty.createFloat(this.mCenterX);
            this.mHwCenterY = CanvasProperty.createFloat(this.mCenterY);
            this.mHwCirclePaint = CanvasProperty.createPaint(this.mCirclePaint);
            this.mHwCircleRadius = CanvasProperty.createFloat(this.mCircleRadius);
            animatorToRadius = new RenderNodeAnimator(this.mHwCircleRadius, maxCircleSize);
            this.mRtCircleAnimator = animatorToRadius;
            animatorToRadius.setTarget(this);
            if (this.mCircleRadius == 0.0f && getMPreviewView() == null) {
                Paint paint = new Paint(this.mCirclePaint);
                paint.setColor(this.mCircleColor);
                paint.setAlpha(0);
                this.mHwCirclePaint = CanvasProperty.createPaint(paint);
                RenderNodeAnimator renderNodeAnimator = new RenderNodeAnimator(this.mHwCirclePaint, 1, 255.0f);
                renderNodeAnimator.setTarget(this);
                renderNodeAnimator.setInterpolator(Interpolators.ALPHA_IN);
                renderNodeAnimator.setDuration(250L);
                renderNodeAnimator.start();
            }
        } else {
            animatorToRadius = getAnimatorToRadius(maxCircleSize);
        }
        ValueAnimator valueAnimator = animatorToRadius;
        try {
            FlingAnimationUtils flingAnimationUtils = this.mFlingAnimationUtils;
            if (flingAnimationUtils != null) {
                flingAnimationUtils.applyDismissing(valueAnimator, this.mCircleRadius, maxCircleSize, f, maxCircleSize);
            }
        } catch (IllegalArgumentException unused) {
            valueAnimator.setDuration(80L);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "LaunchableImageView-->".concat("animatorToRadius: mSupportHardware: " + this.mSupportHardware + ", duration: " + valueAnimator.getDuration()));
        }
        final OplusLaunchableImageView$finishAnimation$timeOut$1 oplusLaunchableImageView$finishAnimation$timeOut$1 = new OplusLaunchableImageView$finishAnimation$timeOut$1();
        oplusLaunchableImageView$finishAnimation$timeOut$1.$animatorToRadius = valueAnimator;
        VarHandle.storeStoreFence();
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.keyguard.view.OplusLaunchableImageView.finishAnimation.2
            public boolean mCanceled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mCanceled = true;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "LaunchableImageView-->animatorToRadius onAnimationCancel");
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                OplusLaunchableImageView.this.removeCallbacks(oplusLaunchableImageView$finishAnimation$timeOut$1);
                OplusLaunchableImageView.this.mFinishing = false;
                if (z || !this.mCanceled) {
                    runnable.run();
                    OplusLaunchableImageView.this.mCircleRadius = maxCircleSize;
                } else {
                    runnable2.run();
                    OplusLaunchableImageView oplusLaunchableImageView = OplusLaunchableImageView.this;
                    oplusLaunchableImageView.mResetCircle = true;
                    oplusLaunchableImageView.mCircleRadius = 0.0f;
                }
                OplusLaunchableImageView.this.invalidate();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "LaunchableImageView-->animatorToRadius onAnimationEnd");
                }
            }
        });
        valueAnimator.start();
        setImageAlpha(0.0f, true);
        if (getMPreviewView() != null) {
            View mPreviewView = getMPreviewView();
            if (mPreviewView != null) {
                mPreviewView.setVisibility(0);
            }
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(getMPreviewView(), getLeft() + this.mCenterX, getTop() + this.mCenterY, this.mCircleRadius, maxCircleSize);
            this.mPreviewClipper = animatorCreateCircularReveal;
            try {
                FlingAnimationUtils flingAnimationUtils2 = this.mFlingAnimationUtils;
                if (flingAnimationUtils2 != null) {
                    flingAnimationUtils2.applyDismissing(animatorCreateCircularReveal, this.mCircleRadius, maxCircleSize, f, maxCircleSize);
                }
            } catch (IllegalArgumentException unused2) {
                Animator animator = this.mPreviewClipper;
                if (animator != null) {
                    animator.setDuration(80L);
                }
            }
            Animator animator2 = this.mPreviewClipper;
            if (animator2 != null) {
                animator2.addListener(this.mClipEndListener);
            }
            Animator animator3 = this.mPreviewClipper;
            if (animator3 != null) {
                animator3.start();
            }
            if (this.mSupportHardware) {
                long duration = valueAnimator.getDuration();
                RenderNodeAnimator renderNodeAnimator2 = new RenderNodeAnimator(this.mHwCirclePaint, 1, 0.0f);
                renderNodeAnimator2.setDuration(duration);
                renderNodeAnimator2.setInterpolator(Interpolators.ALPHA_OUT);
                renderNodeAnimator2.setTarget(this);
                renderNodeAnimator2.start();
            }
        }
        postDelayed(oplusLaunchableImageView$finishAnimation$timeOut$1, valueAnimator.getDuration() + 32);
    }

    public final ValueAnimator getAnimatorToRadius(float f) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.mCircleRadius, f);
        this.mCircleAnimator = valueAnimatorOfFloat;
        this.mCircleStartValue = this.mCircleRadius;
        boolean z = f == 0.0f;
        this.mCircleWillBeHidden = z;
        if (!z) {
            this.mCircleAlpha = 1.0f;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        valueAnimatorOfFloat.addListener(this.mCircleEndListener);
        return valueAnimatorOfFloat;
    }

    public final float getCircleRadius() {
        return this.mCircleRadius;
    }

    public final float getDragAbsTranslation() {
        return this.dragAbsTranslation;
    }

    public final Rect getIconCurrentRect() {
        Rect rect = new Rect();
        if (getDrawable() == null) {
            KgdLogUtil.e(TAG, "getIconCurrentRect drawable is null");
            return rect;
        }
        float intrinsicWidth = getDrawable().getIntrinsicWidth() * this.mImageScale;
        float intrinsicHeight = getDrawable().getIntrinsicHeight() * this.mImageScale;
        float x = getX() - (((this.mImageScale - 1.0f) * getWidth()) / 2.0f);
        float y = getY() - (((this.mImageScale - 1.0f) * getHeight()) / 2.0f);
        float paddingLeft = (getPaddingLeft() * this.mImageScale) + x;
        float paddingTop = (getPaddingTop() * this.mImageScale) + y;
        int i = (int) paddingLeft;
        rect.left = i;
        int i2 = (int) paddingTop;
        rect.top = i2;
        rect.right = i + ((int) intrinsicWidth);
        rect.bottom = i2 + ((int) intrinsicHeight);
        return rect;
    }

    public final Rect getIconOriginRect() {
        return new Rect((int) ((getPaddingLeft() + getLeft()) - getTranslationX()), (int) ((getPaddingTop() + getTop()) - getTranslationY()), (int) ((getRight() - getPaddingRight()) - getTranslationX()), (int) ((getBottom() - getPaddingBottom()) - getTranslationY()));
    }

    public final float getMImageScale() {
        return this.mImageScale;
    }

    @Override // com.android.systemui.animation.view.LaunchableImageView
    public View getMPreviewView() {
        return this.mPreviewView;
    }

    @Override // com.android.systemui.animation.view.LaunchableImageView, com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    public final float getRestingAlpha() {
        return this.mRestingAlpha;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().addColorChangeCallback(this);
    }

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public final void onColorChanged(int i, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onColorChanged isLight = ", ", isLeft: ", "LaunchableImageView-->", z, this.mIsLeft));
        }
        if (z) {
            this.mNormalColor = -16777216;
            this.mDarkIconColor = -1;
        } else {
            this.mNormalColor = -1;
            this.mDarkIconColor = -16777216;
        }
        this.mCircleColor = this.mNormalColor;
        updateIconColor();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().removeColorChangeCallback(this);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        CanvasProperty<Float> canvasProperty;
        Drawable drawable;
        boolean zIsHardwareAccelerated = canvas.isHardwareAccelerated();
        this.mSupportHardware = zIsHardwareAccelerated;
        float f = this.mCircleRadius;
        if (f > 0.0f || this.mFinishing || this.mResetCircle) {
            if (this.mFinishing && zIsHardwareAccelerated && (canvasProperty = this.mHwCenterX) != null) {
                ((RecordingCanvas) canvas).drawCircle(canvasProperty, this.mHwCenterY, this.mHwCircleRadius, this.mHwCirclePaint);
            } else {
                float f2 = this.mMinBackgroundRadius;
                float f3 = (f - f2) / (f2 * 0.5f);
                if (1.0f <= f3) {
                    f3 = 1.0f;
                }
                if (0.0f >= f3) {
                    f3 = 0.0f;
                }
                float f4 = (f3 * 0.5f) + 0.5f;
                View mPreviewView = getMPreviewView();
                if (mPreviewView != null && mPreviewView.getVisibility() == 0) {
                    float f5 = this.mCircleRadius;
                    float f6 = this.mCircleStartRadius;
                    float f7 = f5 - f6;
                    if (0.0f >= f7) {
                        f7 = 0.0f;
                    }
                    f4 *= 1.0f - (f7 / (this.mMaxCircleSize - f6));
                }
                int iArgb = Color.argb((int) (Color.alpha(this.mCircleColor) * f4), Color.red(this.mCircleColor), Color.green(this.mCircleColor), Color.blue(this.mCircleColor));
                Paint paint = this.mCirclePaint;
                if (paint != null) {
                    paint.setColor(iArgb);
                }
                Paint paint2 = this.mCirclePaint;
                if (paint2 != null) {
                    paint2.setAlpha((int) (this.mCircleAlpha * 255.0f));
                }
                Paint paint3 = this.mCirclePaint;
                if (paint3 != null) {
                    canvas.drawCircle(this.mCenterX, this.mCenterY, this.mCircleRadius, paint3);
                }
            }
            if (this.mResetCircle && this.mCircleRadius == 0.0f) {
                this.mResetCircle = false;
            }
        }
        canvas.save();
        float f8 = this.mImageScale;
        canvas.scale(f8, f8, 0.0f, 0.0f);
        TransitionAnimator.State state = this.state;
        if (state == null) {
            float intrinsicWidth = (1.0f - this.mImageScale) * ((getDrawable().getIntrinsicWidth() / 2) + getPaddingLeft());
            float f9 = this.mImageScale;
            canvas.translate(intrinsicWidth / f9, ((1.0f - f9) * ((getDrawable().getIntrinsicHeight() / 2) + getPaddingTop())) / this.mImageScale);
            super.onDraw(canvas);
        } else {
            int saveCount = canvas.getSaveCount();
            canvas.save();
            Drawable drawable2 = getDrawable();
            LayerDrawable layerDrawable = drawable2 instanceof LayerDrawable ? (LayerDrawable) drawable2 : null;
            if (layerDrawable != null && (drawable = layerDrawable.getDrawable(2)) != null) {
                float left = state.getLeft() - getX();
                float width = state.getWidth();
                float intrinsicWidth2 = drawable.getIntrinsicWidth();
                float f10 = this.mImageScale;
                float f11 = (((width - (intrinsicWidth2 * f10)) / 2.0f) + left) / f10;
                float top = state.getTop() - getY();
                float height = state.getHeight();
                float intrinsicHeight = drawable.getIntrinsicHeight();
                float f12 = this.mImageScale;
                float f13 = (((height - (intrinsicHeight * f12)) / 2.0f) + top) / f12;
                RectF rectF = this.rectF;
                rectF.left = ((drawable.getIntrinsicWidth() - (state.getWidth() / this.mImageScale)) / 2.0f) + f11;
                rectF.top = ((drawable.getIntrinsicHeight() - (state.getHeight() / this.mImageScale)) / 2.0f) + f13;
                rectF.right = (state.getWidth() / this.mImageScale) + rectF.left;
                rectF.bottom = (state.getHeight() / this.mImageScale) + rectF.top;
                this.path.reset();
                float fMax = (Math.max(state.getTopCornerRadius(), state.getBottomCornerRadius()) / Math.max(state.getWidth() / getContext().getResources().getDisplayMetrics().widthPixels, state.getHeight() / getContext().getResources().getDisplayMetrics().heightPixels)) / this.mImageScale;
                this.path.addRoundRect(this.rectF, fMax, fMax, Path.Direction.CW);
                canvas.clipPath(this.path);
                this.paint.reset();
                this.paint.setColor(8421504);
                this.paint.setAlpha((int) (getImageAlpha() * 0.3d));
                this.paint.setStyle(Paint.Style.FILL);
                canvas.drawRect(this.rectF, this.paint);
                canvas.translate(f11, f13);
                drawable.draw(canvas);
                canvas.restoreToCount(saveCount);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mCenterX = ((getPaddingLeft() + getWidth()) - getPaddingRight()) / 2;
        this.mCenterY = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
        this.mMaxCircleSize = getMaxCircleSize();
    }

    public final void setAnimatorState(TransitionAnimator.State state) {
        this.state = state;
    }

    public final void setCircleRadius(float f, boolean z, boolean z2) {
        PropertyValuesHolder propertyValuesHolder;
        View mPreviewView;
        long jAbs;
        View mPreviewView2;
        View mPreviewView3;
        ValueAnimator valueAnimator = this.mCircleAnimator;
        int i = 0;
        boolean z3 = (valueAnimator != null && this.mCircleWillBeHidden) || (valueAnimator == null && this.mCircleRadius == 0.0f);
        boolean z4 = f == 0.0f;
        if (z3 == z4 || z2) {
            if (valueAnimator == null) {
                this.mCircleRadius = f;
                updateIconColor();
                invalidate();
                if (!z4 || (mPreviewView = getMPreviewView()) == null) {
                    return;
                }
                mPreviewView.setVisibility(4);
                return;
            }
            if (this.mCircleWillBeHidden) {
                return;
            }
            float f2 = f - this.mMinBackgroundRadius;
            PropertyValuesHolder[] values = valueAnimator.getValues();
            if (values != null && (propertyValuesHolder = values[0]) != null) {
                propertyValuesHolder.setFloatValues(this.mCircleStartValue + f2, f);
            }
            ValueAnimator valueAnimator2 = this.mCircleAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.setCurrentPlayTime(valueAnimator2.getCurrentPlayTime());
                return;
            }
            return;
        }
        cancelAnimator(valueAnimator);
        cancelAnimator(this.mRtCircleAnimator);
        cancelAnimator(this.mPreviewClipper);
        ValueAnimator animatorToRadius = getAnimatorToRadius(f);
        Interpolator interpolator = f == 0.0f ? Interpolators.FAST_OUT_LINEAR_IN : Interpolators.LINEAR_OUT_SLOW_IN;
        animatorToRadius.setInterpolator(interpolator);
        if (z) {
            jAbs = 250;
        } else {
            jAbs = (long) ((Math.abs(this.mCircleRadius - f) / this.mMinBackgroundRadius) * 80.0f);
            if (jAbs > 200) {
                jAbs = 200;
            }
        }
        animatorToRadius.setDuration(jAbs);
        animatorToRadius.start();
        if (getMPreviewView() == null || (mPreviewView2 = getMPreviewView()) == null || mPreviewView2.getVisibility() != 0 || (mPreviewView3 = getMPreviewView()) == null || !mPreviewView3.isAttachedToWindow()) {
            return;
        }
        View mPreviewView4 = getMPreviewView();
        if (mPreviewView4 != null) {
            mPreviewView4.setVisibility(0);
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(getMPreviewView(), getLeft() + this.mCenterX, getTop() + this.mCenterY, this.mCircleRadius, f);
        this.mPreviewClipper = animatorCreateCircularReveal;
        if (animatorCreateCircularReveal != null) {
            animatorCreateCircularReveal.setInterpolator(interpolator);
        }
        Animator animator = this.mPreviewClipper;
        if (animator != null) {
            animator.setDuration(jAbs);
        }
        Animator animator2 = this.mPreviewClipper;
        if (animator2 != null) {
            animator2.addListener(this.mClipEndListener);
        }
        Animator animator3 = this.mPreviewClipper;
        if (animator3 != null) {
            animator3.addListener(new C20791(this, i));
        }
        Animator animator4 = this.mPreviewClipper;
        if (animator4 != null) {
            animator4.start();
        }
    }

    public final void setCircleRadiusWithoutAnimation(float f) {
        cancelAnimator(this.mCircleAnimator);
        cancelAnimator(this.mRtCircleAnimator);
        setCircleRadius(f, false, true);
    }

    public final void setDragAbsTranslation(float f) {
        this.dragAbsTranslation = f;
    }

    public final void setImageAlpha(float f, boolean z) {
        cancelAnimator(this.mAlphaAnimator);
        int i = (int) (f * 255.0f);
        Drawable background = getBackground();
        if (!z) {
            if (background != null) {
                background.mutate().setAlpha(i);
            }
            setImageAlpha(i);
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getImageAlpha(), i);
        this.mAlphaAnimator = valueAnimatorOfInt;
        C20801 c20801 = new C20801();
        c20801.$background = background;
        c20801.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(c20801);
        valueAnimatorOfInt.addListener(this.mAlphaEndListener);
        valueAnimatorOfInt.setInterpolator(f == 0.0f ? Interpolators.FAST_OUT_LINEAR_IN : Interpolators.LINEAR_OUT_SLOW_IN);
        valueAnimatorOfInt.setDuration((long) ((f > ((float) getImageAlpha()) ? 200L : 400L) * Math.min(1.0f, Math.abs(r7 - i) / 255.0f)));
        valueAnimatorOfInt.start();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        updateIconColor();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        updateIconColor();
    }

    public final void setImageScale() {
        cancelAnimator(this.mScaleAnimator);
        this.mImageScale = 1.0f;
        invalidate();
    }

    public final void setKeyguardThemeColoringType(int i) {
    }

    @Override // com.android.systemui.animation.view.LaunchableImageView
    public void setMPreviewView(View view) {
        this.mPreviewView = view;
    }

    public final void updateIconColor() {
        Drawable drawableMutate;
        Drawable drawableMutate2;
        if (getDrawable() == null || this.mMinBackgroundRadius == 0) {
            return;
        }
        Drawable drawableMutate3 = getDrawable().mutate();
        LayerDrawable layerDrawable = drawableMutate3 instanceof LayerDrawable ? (LayerDrawable) drawableMutate3 : null;
        if (layerDrawable != null) {
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.affordance_foreground_icon);
            drawableMutate3 = drawableFindDrawableByLayerId != null ? drawableFindDrawableByLayerId.mutate() : null;
        }
        float f = this.mCircleRadius / this.mMinBackgroundRadius;
        if (1.0f <= f) {
            f = 1.0f;
        }
        ArgbEvaluator argbEvaluator = this.mColorInterpolator;
        if (argbEvaluator != null) {
            int iIntValue = ((Integer) argbEvaluator.evaluate(f, Integer.valueOf(this.mNormalColor), Integer.valueOf(this.mDarkIconColor))).intValue();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                String hexString = Integer.toHexString(iIntValue);
                String hexString2 = Integer.toHexString(this.mNormalColor);
                String hexString3 = Integer.toHexString(this.mDarkIconColor);
                int i = ((ImageView) this).mLeft;
                Drawable drawable = getDrawable();
                StringBuilder sbM = ConstraintSet$$ExternalSyntheticOutline0.m("updateIconColor finally color :", hexString, ", alpha :", f, ", NormalColor: ");
                ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, hexString2, ", DarkIconColor: ", hexString3, ", mLeft: ");
                sbM.append(i);
                sbM.append(", drawable: ");
                sbM.append(drawable);
                Log.d("SystemUi--Keyguard", "LaunchableImageView-->".concat(sbM.toString()));
            }
            if (drawableMutate3 != null) {
                drawableMutate3.setColorFilter(new PorterDuffColorFilter(iIntValue, PorterDuff.Mode.SRC_ATOP));
            }
        }
        if (layerDrawable != null) {
            Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.affordance_background_circle);
            if (drawableFindDrawableByLayerId2 != null && (drawableMutate2 = drawableFindDrawableByLayerId2.mutate()) != null) {
                drawableMutate2.setColorFilter(new PorterDuffColorFilter(1719697536, PorterDuff.Mode.SRC_ATOP));
            }
            Drawable drawableFindDrawableByLayerId3 = layerDrawable.findDrawableByLayerId(R.id.affordance_background_circle_stroke);
            if (drawableFindDrawableByLayerId3 == null || (drawableMutate = drawableFindDrawableByLayerId3.mutate()) == null) {
                return;
            }
            drawableMutate.setColorFilter(new PorterDuffColorFilter(452984831, PorterDuff.Mode.SRC_ATOP));
        }
    }

    public OplusLaunchableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ OplusLaunchableImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public OplusLaunchableImageView(Context context) {
        this(context, null, 0, 6, null);
    }
}
