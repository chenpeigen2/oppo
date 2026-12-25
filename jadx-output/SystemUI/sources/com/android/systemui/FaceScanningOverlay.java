package com.android.systemui;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.IndentingPrintWriter;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import com.android.app.animation.Interpolators;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.Utils;
import com.android.systemui.ScreenDecorations;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.ScreenDecorationsLogger;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FaceScanningOverlay extends ScreenDecorations.DisplayCutoutView {
    public static final Companion Companion = new Companion();
    private final AuthController authController;
    private ValueAnimator cameraProtectionAnimator;
    public int cameraProtectionColor;
    private Runnable hideOverlayRunnable;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public int lockscreenAnimationColor;
    private final ScreenDecorationsLogger logger;
    private final Executor mainExecutor;
    public int onScrimColor;
    private AnimatorSet rimAnimator;
    private final Paint rimPaint;
    public float rimProgress;
    private final RectF rimRect;
    private final ShadeInteractor shadeInteractor;
    public boolean showScanningAnim;
    private final StatusBarStateController statusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Companion {
        public static final void access$scalePath(Companion companion, Path path, float f) {
            companion.getClass();
            Matrix matrix = new Matrix();
            RectF rectF = new RectF();
            path.computeBounds(rectF, true);
            matrix.setScale(f, f, rectF.centerX(), rectF.centerY());
            path.transform(matrix);
        }
    }

    public FaceScanningOverlay(Context context, int i, StatusBarStateController statusBarStateController, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardInteractor keyguardInteractor, ShadeInteractor shadeInteractor, Executor executor, ScreenDecorationsLogger screenDecorationsLogger, AuthController authController) {
        super(context, i);
        this.statusBarStateController = statusBarStateController;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardInteractor = keyguardInteractor;
        this.shadeInteractor = shadeInteractor;
        this.mainExecutor = executor;
        this.logger = screenDecorationsLogger;
        this.authController = authController;
        this.rimPaint = new Paint();
        this.rimProgress = 0.5f;
        this.rimRect = new RectF();
        this.cameraProtectionColor = -16777216;
        this.lockscreenAnimationColor = Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColorAccent, 0, getContext());
        this.onScrimColor = getContext().getColor(android.R.color.profile_badge_2);
        setVisibility(4);
    }

    public static final void access$hide(FaceScanningOverlay faceScanningOverlay) {
        faceScanningOverlay.setVisibility(4);
        Runnable runnable = faceScanningOverlay.hideOverlayRunnable;
        if (runnable != null) {
            runnable.run();
        }
        faceScanningOverlay.hideOverlayRunnable = null;
        faceScanningOverlay.requestLayout();
    }

    public static final void access$updateRimAlpha(FaceScanningOverlay faceScanningOverlay, ValueAnimator valueAnimator) {
        faceScanningOverlay.rimPaint.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        faceScanningOverlay.invalidate();
    }

    private final int getFaceScanningAnimationColor() {
        return ((((Boolean) this.shadeInteractor.isAnyFullyExpanded().getValue()).booleanValue() || ((Boolean) this.keyguardInteractor.primaryBouncerShowing.getValue()).booleanValue()) || ((((Boolean) this.keyguardInteractor.getAlternateBouncerShowing().getValue()).booleanValue() || this.authController.isShowing()) && this.authController.isSfpsSupported())) ? this.onScrimColor : this.lockscreenAnimationColor;
    }

    public final ValueAnimator createRimDisappearAnimator(float f, long j, TimeInterpolator timeInterpolator) {
        int i = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.rimProgress, f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        FaceScanningOverlay$createRimAppearAnimator$1$1 faceScanningOverlay$createRimAppearAnimator$1$1 = new FaceScanningOverlay$createRimAppearAnimator$1$1(i);
        faceScanningOverlay$createRimAppearAnimator$1$1.$tmp0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(faceScanningOverlay$createRimAppearAnimator$1$1);
        valueAnimatorOfFloat.addListener(new FaceScanningOverlay$faceScanningRimAnimator$1$1(this, i));
        return valueAnimatorOfFloat;
    }

    @Override // com.android.systemui.DisplayCutoutBaseView
    public void drawCutoutProtection(Canvas canvas) {
        if (this.protectionRect.isEmpty()) {
            return;
        }
        if (this.rimProgress > 0.5f) {
            Path path = new Path(this.protectionPath);
            Companion.access$scalePath(Companion, path, this.rimProgress);
            this.rimPaint.setStyle(Paint.Style.FILL);
            int alpha = this.rimPaint.getAlpha();
            this.rimPaint.setColor(ColorUtils.blendARGB(getFaceScanningAnimationColor(), -1, this.statusBarStateController.getDozeAmount()));
            this.rimPaint.setAlpha(alpha);
            canvas.drawPath(path, this.rimPaint);
        }
        if (getCameraProtectionProgress() > 0.5f) {
            Path path2 = new Path(this.protectionPath);
            Companion.access$scalePath(Companion, path2, getCameraProtectionProgress());
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(this.cameraProtectionColor);
            canvas.drawPath(path2, this.paint);
        }
    }

    @Override // com.android.systemui.DisplayCutoutBaseView
    public void dump(PrintWriter printWriter) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.increaseIndent();
        indentingPrintWriterAsIndenting.println("FaceScanningOverlay:");
        super.dump(indentingPrintWriterAsIndenting);
        indentingPrintWriterAsIndenting.println("rimProgress=" + this.rimProgress);
        indentingPrintWriterAsIndenting.println("rimRect=" + this.rimRect);
        indentingPrintWriterAsIndenting.println("this=" + this);
        indentingPrintWriterAsIndenting.decreaseIndent();
    }

    @Override // com.android.systemui.DisplayCutoutBaseView
    public final void enableShowProtection(boolean z) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        int i = 1;
        int i2 = 0;
        boolean z2 = this.keyguardUpdateMonitor.isFaceAuthOrDetectionRunning() || this.authController.isShowing() || this.mDebug;
        boolean isFaceAuthenticated = this.keyguardUpdateMonitor.getIsFaceAuthenticated();
        boolean z3 = z2 && z;
        if (z3 == this.showScanningAnim) {
            return;
        }
        this.logger.cameraProtectionShownOrHidden(z3, this.keyguardUpdateMonitor.isFaceAuthOrDetectionRunning(), this.authController.isShowing(), isFaceAuthenticated, z, this.showScanningAnim);
        this.showScanningAnim = z3;
        updateProtectionBoundingPath();
        if (this.showScanningAnim) {
            setVisibility(0);
            requestLayout();
        }
        AnimatorSet animatorSet3 = this.rimAnimator;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getCameraProtectionProgress(), this.showScanningAnim ? 1.0f : 0.5f);
        valueAnimatorOfFloat.setStartDelay(this.showScanningAnim ? 0L : isFaceAuthenticated ? 400L : 200L);
        valueAnimatorOfFloat.setDuration(this.showScanningAnim ? 250L : isFaceAuthenticated ? 500L : 300L);
        valueAnimatorOfFloat.setInterpolator(this.showScanningAnim ? Interpolators.STANDARD_ACCELERATE : isFaceAuthenticated ? Interpolators.STANDARD : Interpolators.STANDARD_DECELERATE);
        FaceScanningOverlay$createRimAppearAnimator$1$1 faceScanningOverlay$createRimAppearAnimator$1$1 = new FaceScanningOverlay$createRimAppearAnimator$1$1(i);
        faceScanningOverlay$createRimAppearAnimator$1$1.$tmp0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(faceScanningOverlay$createRimAppearAnimator$1$1);
        valueAnimatorOfFloat.addListener(new FaceScanningOverlay$faceScanningRimAnimator$1$1(this, i));
        if (this.showScanningAnim) {
            AnimatorSet animatorSet4 = new AnimatorSet();
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 1.125f);
            valueAnimatorOfFloat2.setDuration(250L);
            valueAnimatorOfFloat2.setInterpolator(Interpolators.STANDARD_DECELERATE);
            FaceScanningOverlay$createRimAppearAnimator$1$1 faceScanningOverlay$createRimAppearAnimator$1$12 = new FaceScanningOverlay$createRimAppearAnimator$1$1(i2);
            faceScanningOverlay$createRimAppearAnimator$1$12.$tmp0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(faceScanningOverlay$createRimAppearAnimator$1$12);
            animatorSet4.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet2 = animatorSet4;
        } else {
            if (isFaceAuthenticated) {
                AnimatorSet animatorSet5 = new AnimatorSet();
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(255, 0);
                valueAnimatorOfInt.setDuration(400L);
                valueAnimatorOfInt.setInterpolator(Interpolators.LINEAR);
                int i3 = 3;
                FaceScanningOverlay$createRimAppearAnimator$1$1 faceScanningOverlay$createRimAppearAnimator$1$13 = new FaceScanningOverlay$createRimAppearAnimator$1$1(i3);
                faceScanningOverlay$createRimAppearAnimator$1$13.$tmp0 = this;
                VarHandle.storeStoreFence();
                valueAnimatorOfInt.addUpdateListener(faceScanningOverlay$createRimAppearAnimator$1$13);
                valueAnimatorOfInt.addListener(new FaceScanningOverlay$faceScanningRimAnimator$1$1(this, i3));
                animatorSet5.playTogether(createRimDisappearAnimator(1.25f, 400L, Interpolators.STANDARD_DECELERATE), valueAnimatorOfInt);
                AnimatorSet animatorSet6 = new AnimatorSet();
                animatorSet6.playTogether(animatorSet5, valueAnimatorOfFloat);
                animatorSet = animatorSet6;
            } else {
                AnimatorSet animatorSet7 = new AnimatorSet();
                animatorSet7.playTogether(createRimDisappearAnimator(1.0f, 200L, Interpolators.STANDARD), valueAnimatorOfFloat);
                animatorSet = animatorSet7;
            }
            animatorSet.addListener(new FaceScanningOverlay$faceScanningRimAnimator$1$1(this, i2));
            animatorSet2 = animatorSet;
        }
        this.rimAnimator = animatorSet2;
        animatorSet2.start();
    }

    public final AuthController getAuthController() {
        return this.authController;
    }

    public final Runnable getHideOverlayRunnable() {
        return this.hideOverlayRunnable;
    }

    public final KeyguardInteractor getKeyguardInteractor() {
        return this.keyguardInteractor;
    }

    public final KeyguardUpdateMonitor getKeyguardUpdateMonitor() {
        return this.keyguardUpdateMonitor;
    }

    public final ScreenDecorationsLogger getLogger() {
        return this.logger;
    }

    public final Executor getMainExecutor() {
        return this.mainExecutor;
    }

    public final ShadeInteractor getShadeInteractor() {
        return this.shadeInteractor;
    }

    public final StatusBarStateController getStatusBarStateController() {
        return this.statusBarStateController;
    }

    @Override // com.android.systemui.ScreenDecorations.DisplayCutoutView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.mBounds.isEmpty()) {
            super.onMeasure(i, i2);
            return;
        }
        if (!this.showScanningAnim) {
            setMeasuredDimension(View.resolveSizeAndState(this.mBoundingRect.width(), i, 0), View.resolveSizeAndState(this.mBoundingRect.height(), i2, 0));
            return;
        }
        this.mTotalBounds.set(this.mBoundingRect);
        Rect rect = this.mTotalBounds;
        RectF rectF = this.rimRect;
        rect.union((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        int iResolveSizeAndState = View.resolveSizeAndState(this.mTotalBounds.width(), i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(this.mTotalBounds.height(), i2, 0);
        this.logger.boundingRect(this.rimRect, "onMeasure: Face scanning animation");
        this.logger.boundingRect(this.mBoundingRect, "onMeasure: Display cutout view bounding rect");
        this.logger.boundingRect(this.mTotalBounds, "onMeasure: TotalBounds");
        this.logger.onMeasureDimensions(i, i2, iResolveSizeAndState, iResolveSizeAndState2);
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // com.android.systemui.ScreenDecorations.DisplayCutoutView
    public void setColor(int i) {
        this.cameraProtectionColor = i;
        invalidate();
    }

    public final void setHideOverlayRunnable(Runnable runnable) {
        this.hideOverlayRunnable = runnable;
    }

    @Override // com.android.systemui.DisplayCutoutBaseView
    public final void updateProtectionBoundingPath() {
        super.updateProtectionBoundingPath();
        this.rimRect.set(this.protectionRect);
        this.rimRect.scale(this.rimProgress);
    }
}
