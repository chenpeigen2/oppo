package com.android.wm.shell.shared.startingsurface;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.MathUtils;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.window.SplashScreenView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SplashScreenExitAnimationUtils {
    private static final boolean DEBUG_EXIT_ANIMATION = false;
    private static final boolean DEBUG_EXIT_ANIMATION_BLEND = false;
    private static final boolean DEBUG_EXIT_FADE_ANIMATION = false;
    private static final Interpolator ICON_INTERPOLATOR = new PathInterpolator(0.15f, 0.0f, 1.0f, 1.0f);
    private static final Interpolator MASK_RADIUS_INTERPOLATOR = new PathInterpolator(0.0f, 0.0f, 0.4f, 1.0f);
    private static final Interpolator SHIFT_UP_INTERPOLATOR = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
    private static final String TAG = "SplashScreenExitAnimationUtils";
    public static final int TYPE_FADE_OUT = 1;
    public static final int TYPE_RADIAL_VANISH_SLIDE_UP = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public @interface ExitAnimationType {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @SuppressLint({"ViewConstructor"})
    public class RadialVanishAnimation extends View {
        private final Point mCircleCenter;
        private int mFinishRadius;
        private int mInitRadius;
        private final Matrix mVanishMatrix;
        private final Paint mVanishPaint;
        private final ViewGroup mView;

        public RadialVanishAnimation(ViewGroup viewGroup) {
            super(viewGroup.getContext());
            this.mCircleCenter = new Point();
            this.mVanishMatrix = new Matrix();
            Paint paint = new Paint(1);
            this.mVanishPaint = paint;
            this.mView = viewGroup;
            viewGroup.addView(this);
            if (getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) getLayoutParams()).setMargins(0, 0, 0, 0);
            }
            paint.setAlpha(0);
        }

        public void onAnimationProgress(float f) {
            if (this.mVanishPaint.getShader() == null) {
                return;
            }
            float interpolation = SplashScreenExitAnimationUtils.MASK_RADIUS_INTERPOLATOR.getInterpolation(f);
            float interpolation2 = Interpolators.ALPHA_OUT.getInterpolation(f);
            float f2 = ((this.mFinishRadius - r1) * interpolation) + this.mInitRadius;
            this.mVanishMatrix.setScale(f2, f2);
            Matrix matrix = this.mVanishMatrix;
            Point point = this.mCircleCenter;
            matrix.postTranslate(point.x, point.y);
            this.mVanishPaint.getShader().setLocalMatrix(this.mVanishMatrix);
            this.mVanishPaint.setAlpha(Math.round(interpolation2 * 255.0f));
            postInvalidate();
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            canvas.drawRect(0.0f, 0.0f, this.mView.getWidth(), this.mView.getHeight(), this.mVanishPaint);
        }

        public void setCircleCenter(int i, int i2) {
            this.mCircleCenter.set(i, i2);
        }

        public void setRadialPaintParam(int[] iArr, float[] fArr) {
            this.mVanishPaint.setShader(new RadialGradient(0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP));
            this.mVanishPaint.setBlendMode(BlendMode.DST_OUT);
        }

        public void setRadius(int i, int i2) {
            this.mInitRadius = i;
            this.mFinishRadius = i2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShiftUpAnimation {
        private final SyncRtSurfaceTransactionApplier mApplier;
        private final Rect mFirstWindowFrame;
        private final SurfaceControl mFirstWindowSurface;
        private final float mFromYDelta;
        private final int mMainWindowShiftLength;
        private final View mOccludeHoleView;
        private final ViewGroup mSplashScreenView;
        private final Matrix mTmpTransform = new Matrix();
        private final float mToYDelta;
        private final TransactionPool mTransactionPool;

        public ShiftUpAnimation(float f, float f2, View view, SurfaceControl surfaceControl, ViewGroup viewGroup, TransactionPool transactionPool, Rect rect, int i, float f3) {
            int i2 = rect.top;
            this.mFromYDelta = i2 - Math.max(i2, f3);
            this.mToYDelta = f2;
            this.mOccludeHoleView = view;
            this.mApplier = new SyncRtSurfaceTransactionApplier(view);
            this.mFirstWindowSurface = surfaceControl;
            this.mSplashScreenView = viewGroup;
            this.mTransactionPool = transactionPool;
            this.mFirstWindowFrame = rect;
            this.mMainWindowShiftLength = i;
        }

        public void finish() {
            SurfaceControl surfaceControl = this.mFirstWindowSurface;
            if (surfaceControl == null || !surfaceControl.isValid()) {
                return;
            }
            SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
            if (this.mSplashScreenView.isAttachedToWindow()) {
                transactionAcquire.setFrameTimelineVsync(Choreographer.getSfInstance().getVsyncId());
                this.mApplier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(this.mFirstWindowSurface).withWindowCrop((Rect) null).withMergeTransaction(transactionAcquire).build()});
            } else {
                transactionAcquire.setWindowCrop(this.mFirstWindowSurface, null);
                transactionAcquire.apply();
            }
            this.mTransactionPool.release(transactionAcquire);
            Choreographer sfInstance = Choreographer.getSfInstance();
            SurfaceControl surfaceControl2 = this.mFirstWindowSurface;
            Objects.requireNonNull(surfaceControl2);
            SplashScreenExitAnimationUtils$ShiftUpAnimation$$ExternalSyntheticLambda0 splashScreenExitAnimationUtils$ShiftUpAnimation$$ExternalSyntheticLambda0 = new SplashScreenExitAnimationUtils$ShiftUpAnimation$$ExternalSyntheticLambda0();
            splashScreenExitAnimationUtils$ShiftUpAnimation$$ExternalSyntheticLambda0.f$0 = surfaceControl2;
            VarHandle.storeStoreFence();
            sfInstance.postCallback(4, splashScreenExitAnimationUtils$ShiftUpAnimation$$ExternalSyntheticLambda0, null);
        }

        public void onAnimationProgress(float f) {
            SurfaceControl surfaceControl = this.mFirstWindowSurface;
            if (surfaceControl != null && surfaceControl.isValid() && this.mSplashScreenView.isAttachedToWindow()) {
                float interpolation = SplashScreenExitAnimationUtils.SHIFT_UP_INTERPOLATOR.getInterpolation(f);
                float f2 = this.mFromYDelta;
                float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(this.mToYDelta, f2, interpolation, f2);
                this.mOccludeHoleView.setTranslationY(fM);
                this.mTmpTransform.setTranslate(0.0f, fM);
                SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
                transactionAcquire.setFrameTimelineVsync(Choreographer.getSfInstance().getVsyncId());
                Matrix matrix = this.mTmpTransform;
                Rect rect = this.mFirstWindowFrame;
                matrix.postTranslate(rect.left, rect.top + this.mMainWindowShiftLength);
                this.mApplier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(this.mFirstWindowSurface).withMatrix(this.mTmpTransform).withMergeTransaction(transactionAcquire).build()});
                this.mTransactionPool.release(transactionAcquire);
            }
        }
    }

    private static ValueAnimator createFadeOutAnimation(ViewGroup viewGroup, int i, int i2, float f, float f2, int i3, int i4, Animator.AnimatorListener animatorListener) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(i);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        SplashScreenExitAnimationUtils$$ExternalSyntheticLambda0 splashScreenExitAnimationUtils$$ExternalSyntheticLambda0 = new SplashScreenExitAnimationUtils$$ExternalSyntheticLambda0();
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$0 = i2;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$1 = i;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$2 = viewGroup;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$3 = f;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$4 = f2;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$5 = i3;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$6 = i4;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(splashScreenExitAnimationUtils$$ExternalSyntheticLambda0);
        if (animatorListener != null) {
            valueAnimatorOfFloat.addListener(animatorListener);
        }
        return valueAnimatorOfFloat;
    }

    private static ValueAnimator createRadialVanishSlideUpAnimator(final ViewGroup viewGroup, SurfaceControl surfaceControl, int i, TransactionPool transactionPool, Rect rect, int i2, int i3, float f, float f2, int i4, int i5, Animator.AnimatorListener animatorListener, float f3) {
        final View view;
        final ShiftUpAnimation shiftUpAnimation;
        int height = viewGroup.getHeight();
        int width = viewGroup.getWidth() / 2;
        final RadialVanishAnimation radialVanishAnimation = new RadialVanishAnimation(viewGroup);
        radialVanishAnimation.setCircleCenter(width, 0);
        radialVanishAnimation.setRadius(0, (int) ((((int) Math.sqrt((width * width) + (height * height))) * 1.25f) + 0.5d));
        radialVanishAnimation.setRadialPaintParam(new int[]{-1, -1, 0}, new float[]{0.0f, 0.8f, 1.0f});
        if (surfaceControl == null || !surfaceControl.isValid()) {
            view = null;
            shiftUpAnimation = null;
        } else {
            view = new View(viewGroup.getContext());
            if (viewGroup instanceof SplashScreenView) {
                view.setBackgroundColor(((SplashScreenView) viewGroup).getInitBackgroundColor());
            } else {
                view.setBackgroundColor(isDarkTheme(viewGroup.getContext()) ? -16777216 : -1);
            }
            viewGroup.addView(view, new ViewGroup.LayoutParams(-1, i));
            shiftUpAnimation = new ShiftUpAnimation(0.0f, -i, view, surfaceControl, viewGroup, transactionPool, rect, i, f3);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(i2);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        if (animatorListener != null) {
            valueAnimatorOfFloat.addListener(animatorListener);
        }
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.shared.startingsurface.SplashScreenExitAnimationUtils.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                ShiftUpAnimation shiftUpAnimation2 = shiftUpAnimation;
                if (shiftUpAnimation2 != null) {
                    shiftUpAnimation2.finish();
                }
                viewGroup.removeView(radialVanishAnimation);
                viewGroup.removeView(view);
            }
        });
        SplashScreenExitAnimationUtils$$ExternalSyntheticLambda1 splashScreenExitAnimationUtils$$ExternalSyntheticLambda1 = new SplashScreenExitAnimationUtils$$ExternalSyntheticLambda1();
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$0 = i3;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$1 = i2;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$2 = viewGroup;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$3 = f;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$4 = f2;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$5 = i4;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$6 = i5;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$7 = radialVanishAnimation;
        splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$8 = shiftUpAnimation;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(splashScreenExitAnimationUtils$$ExternalSyntheticLambda1);
        return valueAnimatorOfFloat;
    }

    private static float getProgress(float f, long j, long j2, int i) {
        return MathUtils.constrain(((f * i) - j) / j2, 0.0f, 1.0f);
    }

    private static boolean isDarkTheme(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createFadeOutAnimation$1(int i, int i2, ViewGroup viewGroup, float f, float f2, int i3, int i4, ValueAnimator valueAnimator) {
        View iconView;
        View brandingView;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float interpolation = ICON_INTERPOLATOR.getInterpolation(getProgress(fFloatValue, 0L, i, i2));
        if (viewGroup instanceof SplashScreenView) {
            SplashScreenView splashScreenView = (SplashScreenView) viewGroup;
            iconView = splashScreenView.getIconView();
            brandingView = splashScreenView.getBrandingView();
        } else {
            iconView = null;
            brandingView = null;
        }
        if (iconView != null) {
            iconView.setAlpha((1.0f - interpolation) * f);
        }
        if (brandingView != null) {
            brandingView.setAlpha((1.0f - interpolation) * f2);
        }
        viewGroup.setAlpha(1.0f - Interpolators.ALPHA_OUT.getInterpolation(getProgress(fFloatValue, i3, i4, i2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createRadialVanishSlideUpAnimator$0(int i, int i2, ViewGroup viewGroup, float f, float f2, int i3, int i4, RadialVanishAnimation radialVanishAnimation, ShiftUpAnimation shiftUpAnimation, ValueAnimator valueAnimator) {
        View iconView;
        View brandingView;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float interpolation = ICON_INTERPOLATOR.getInterpolation(getProgress(fFloatValue, 0L, i, i2));
        if (viewGroup instanceof SplashScreenView) {
            SplashScreenView splashScreenView = (SplashScreenView) viewGroup;
            iconView = splashScreenView.getIconView();
            brandingView = splashScreenView.getBrandingView();
        } else {
            iconView = null;
            brandingView = null;
        }
        if (iconView != null) {
            iconView.setAlpha((1.0f - interpolation) * f);
        }
        if (brandingView != null) {
            brandingView.setAlpha((1.0f - interpolation) * f2);
        }
        float progress = getProgress(fFloatValue, i3, i4, i2);
        radialVanishAnimation.onAnimationProgress(progress);
        if (shiftUpAnimation != null) {
            shiftUpAnimation.onAnimationProgress(progress);
        }
    }

    public static void startAnimations(@ExitAnimationType int i, ViewGroup viewGroup, SurfaceControl surfaceControl, int i2, TransactionPool transactionPool, Rect rect, int i3, int i4, float f, float f2, int i5, int i6, Animator.AnimatorListener animatorListener, float f3) {
        (i == 1 ? createFadeOutAnimation(viewGroup, i3, i4, f, f2, i5, i6, animatorListener) : createRadialVanishSlideUpAnimator(viewGroup, surfaceControl, i2, transactionPool, rect, i3, i4, f, f2, i5, i6, animatorListener, f3)).start();
    }

    public static void startAnimations(ViewGroup viewGroup, SurfaceControl surfaceControl, int i, TransactionPool transactionPool, Rect rect, int i2, int i3, float f, float f2, int i4, int i5, Animator.AnimatorListener animatorListener) {
        startAnimations(0, viewGroup, surfaceControl, i, transactionPool, rect, i2, i3, f, f2, i4, i5, animatorListener, 0.0f);
    }
}
