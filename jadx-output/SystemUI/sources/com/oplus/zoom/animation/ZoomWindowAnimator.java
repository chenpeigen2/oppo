package com.oplus.zoom.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.SurfaceControl;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.oplus.zoom.common.LogD;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomParameterHelper;
import com.oplus.zoom.common.ZoomUtil;
import com.oplus.zoom.transition.ZoomTransitionManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomWindowAnimator {
    private static final float ALPHA_SHOW = 1.0f;
    private static final float DOUBLE_FLOAT = 2.0f;
    public static final String DRAG_ZOOM_PANEL_COLOR = "#FFFFFFFF";
    public static final String DRAG_ZOOM_PANEL_COLOR_NIGHT = "#FF4D4D4D";
    private static final float START_BLUR = 80.0f;
    private static final String TAG = "ZoomAnimation";
    private final ShellExecutor mAnimExecutor;
    private Animator mAnimator;
    private Context mContext;
    private boolean mIsAnimRunning;
    private ZoomTransitionManager mTransitionManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ZoomAnimationCallback {
        void notifyReleaseDragBg();

        void onAnimationCancel(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction);

        void onAnimationEnd(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction);

        void onAnimationStart(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction);
    }

    public ZoomWindowAnimator(Context context, ZoomTransitionManager zoomTransitionManager, ShellExecutor shellExecutor) {
        this.mTransitionManager = zoomTransitionManager;
        this.mAnimExecutor = shellExecutor;
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancelAnimation$2() {
        this.mAnimator.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadAnimator$1(SurfaceControl surfaceControl, ZoomAnimationInfo zoomAnimationInfo, Rect rect, SurfaceControl.Transaction transaction, ValueAnimator valueAnimator) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            LogD.d("ZoomAnimation", "leash state error");
            return;
        }
        if (!this.mIsAnimRunning) {
            LogD.d("ZoomAnimation", "current animator has been stopped");
            return;
        }
        valueAnimator.getDuration();
        valueAnimator.getCurrentPlayTime();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int iCenterX = zoomAnimationInfo.startRect.centerX() + ((int) ((zoomAnimationInfo.finishRect.centerX() - zoomAnimationInfo.startRect.centerX()) * fFloatValue));
        int iCenterY = zoomAnimationInfo.startRect.centerY() + ((int) ((zoomAnimationInfo.finishRect.centerY() - zoomAnimationInfo.startRect.centerY()) * fFloatValue));
        float f = zoomAnimationInfo.startScale;
        float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(zoomAnimationInfo.finishScale, f, fFloatValue, f);
        float f2 = zoomAnimationInfo.startAlpha;
        float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(zoomAnimationInfo.finishAlpha, f2, fFloatValue, f2);
        int iWidth = iCenterX - ((int) ((rect.width() * fM) / 2.0f));
        int iHeight = iCenterY - ((int) ((rect.height() * fM) / 2.0f));
        if (zoomAnimationInfo.type == 202) {
            int screenWidth = ZoomDisplayController.getInstance().getScreenWidth();
            int screenHeight = ZoomDisplayController.getInstance().getScreenHeight();
            Rect rect2 = zoomAnimationInfo.startRect;
            int i = rect2.left;
            Rect rect3 = zoomAnimationInfo.finishRect;
            int i2 = rect2.top + ((int) ((rect3.top - r9) * fFloatValue));
            rect.width();
            transaction.setWindowCrop(surfaceControl, screenWidth, screenHeight - ((int) ((screenHeight - rect.height()) * (1.0f - fFloatValue))));
            iHeight = i2;
            iWidth = i + ((int) ((rect3.left - i) * fFloatValue));
        }
        int i3 = zoomAnimationInfo.type;
        if (i3 == 104) {
            Rect rect4 = zoomAnimationInfo.startRect;
            int i4 = rect4.left;
            Rect rect5 = zoomAnimationInfo.finishRect;
            int i5 = i4 + ((int) ((rect5.left - i4) * fFloatValue));
            int i6 = ((int) (fFloatValue * (rect5.top - r5))) + rect4.top;
            iWidth = i5;
            iHeight = i6;
        }
        if (fM != 0.0f) {
            if (i3 != 202 && i3 != 102) {
                iHeight = Math.max(iHeight, ZoomParameterHelper.getInstance().getTopLimitInZoom());
            }
            transaction.setPosition(surfaceControl, iWidth, iHeight).setScale(surfaceControl, fM, fM);
        }
        if (!this.mTransitionManager.isForceHideZoomWindow()) {
            transaction.setAlpha(surfaceControl, fM2);
        }
        transaction.apply();
        LogD.d("ZoomAnimation", "zoom animation update, scale = " + fM + ", position = " + new Point(iWidth, iHeight) + ", time = " + valueAnimator.getCurrentPlayTime() + ",taskBound:" + rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAnimation$0(Animator animator) {
        ZoomUtil.setAnimationThreadUx(true);
        animator.start();
    }

    public void cancelAnimation() {
        Animator animator = this.mAnimator;
        if (animator == null || !animator.isRunning()) {
            return;
        }
        this.mIsAnimRunning = false;
        ZoomAnimationUtils.sAnimating = false;
        ShellExecutor shellExecutor = this.mAnimExecutor;
        ZoomWindowAnimator$$ExternalSyntheticLambda0 zoomWindowAnimator$$ExternalSyntheticLambda0 = new ZoomWindowAnimator$$ExternalSyntheticLambda0(0);
        zoomWindowAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(zoomWindowAnimator$$ExternalSyntheticLambda0);
    }

    public ValueAnimator loadAnimator(SurfaceControl surfaceControl, ZoomAnimationInfo zoomAnimationInfo, SurfaceControl.Transaction transaction, Rect rect) {
        LogD.v("ZoomAnimation", "getAnimator, info : " + zoomAnimationInfo);
        new ValueAnimator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(zoomAnimationInfo.interpolator);
        valueAnimatorOfFloat.setDuration(zoomAnimationInfo.duration);
        ZoomWindowAnimator$$ExternalSyntheticLambda1 zoomWindowAnimator$$ExternalSyntheticLambda1 = new ZoomWindowAnimator$$ExternalSyntheticLambda1();
        zoomWindowAnimator$$ExternalSyntheticLambda1.f$0 = this;
        zoomWindowAnimator$$ExternalSyntheticLambda1.f$1 = surfaceControl;
        zoomWindowAnimator$$ExternalSyntheticLambda1.f$2 = zoomAnimationInfo;
        zoomWindowAnimator$$ExternalSyntheticLambda1.f$3 = rect;
        zoomWindowAnimator$$ExternalSyntheticLambda1.f$4 = transaction;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(zoomWindowAnimator$$ExternalSyntheticLambda1);
        return valueAnimatorOfFloat;
    }

    public void startAnimation(final ZoomAnimationInfo zoomAnimationInfo, Rect rect, final SurfaceControl surfaceControl, final SurfaceControl.Transaction transaction, final ZoomAnimationCallback zoomAnimationCallback) {
        if (zoomAnimationInfo == null || surfaceControl == null || zoomAnimationCallback == null) {
            LogD.w("ZoomAnimation", "startAnimation, something is null");
            return;
        }
        transaction.setLayer(surfaceControl, 30002);
        ValueAnimator valueAnimatorLoadAnimator = loadAnimator(surfaceControl, zoomAnimationInfo, transaction, rect);
        if (valueAnimatorLoadAnimator != null) {
            valueAnimatorLoadAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.zoom.animation.ZoomWindowAnimator.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    if (!ZoomWindowAnimator.this.mTransitionManager.isForceHideZoomWindow()) {
                        transaction.setAlpha(surfaceControl, zoomAnimationInfo.getFinishAlpha());
                    }
                    zoomAnimationCallback.onAnimationCancel(surfaceControl, transaction);
                    transaction.apply();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    LogD.d("ZoomAnimation", "onAnimationEnd " + surfaceControl + "--" + zoomAnimationInfo);
                    ZoomWindowAnimator.this.mIsAnimRunning = false;
                    ZoomAnimationUtils.sAnimating = false;
                    super.onAnimationEnd(animator);
                    zoomAnimationCallback.onAnimationEnd(surfaceControl, transaction);
                    transaction.apply();
                    ZoomUtil.setAnimationThreadUx(false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    ZoomWindowAnimator.this.mIsAnimRunning = true;
                    ZoomAnimationUtils.sAnimating = true;
                    transaction.setPosition(surfaceControl, zoomAnimationInfo.getStartRect().left, zoomAnimationInfo.getStartRect().top).setScale(surfaceControl, zoomAnimationInfo.getStartScale(), zoomAnimationInfo.getStartScale());
                    if (!ZoomWindowAnimator.this.mTransitionManager.isForceHideZoomWindow()) {
                        transaction.setAlpha(surfaceControl, zoomAnimationInfo.getStartAlpha());
                    }
                    zoomAnimationCallback.onAnimationStart(surfaceControl, transaction);
                    transaction.apply();
                }
            });
            cancelAnimation();
            ShellExecutor shellExecutor = this.mAnimExecutor;
            ZoomWindowAnimator$$ExternalSyntheticLambda0 zoomWindowAnimator$$ExternalSyntheticLambda0 = new ZoomWindowAnimator$$ExternalSyntheticLambda0(1);
            zoomWindowAnimator$$ExternalSyntheticLambda0.f$0 = valueAnimatorLoadAnimator;
            VarHandle.storeStoreFence();
            shellExecutor.execute(zoomWindowAnimator$$ExternalSyntheticLambda0);
            this.mAnimator = valueAnimatorLoadAnimator;
        }
    }
}
