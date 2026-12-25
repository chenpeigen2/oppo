package com.oplus.zoom.pointerhandler;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.animation.PathInterpolator;
import com.android.wm.shell.common.ShellExecutor;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.zoom.common.LogD;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomParameterHelper;
import com.oplus.zoom.common.ZoomPositionInfo;
import com.oplus.zoom.common.ZoomUtil;
import com.oplus.zoom.pointerhandler.ZoomDecorPointerHelper;
import com.oplus.zoom.pointerhandler.ZoomPhysicalDragManager;
import com.oplus.zoom.zoomstate.ZoomBaseState;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ZoomBasePointerHandler implements ZoomPhysicalDragManager.PhysicalAnimatorObserver, ZoomDecorPointerHelper.InputHandler {
    private static final float CLOSE_ANIM_TIME_COEFFICIENT = 8.0f;
    private static final int DURATION_TIME = 100;
    public static final int FLAG_OF_EDGE_DEFAULT = 0;
    public static final int FLAG_OF_HEIGHT_EDGE = 2;
    public static final int FLAG_OF_WIDTH_EDGE = 1;
    private static final float LEFT_EDGE_IN_HOT_EDGE = 0.1f;
    private static final float LEFT_EDGE_IN_HOT_EDGE_MOVE_END = 0.5f;
    private static final float RIGHT_EDGE_IN_HOT_EDGE = 1.1f;
    private static final float RIGHT_EDGE_IN_HOT_EDGE_MOVE_END = 0.5f;
    protected static final String TAG = "ZoomPointerHandler";
    private static final float TOP_EDGE_IN_HOT_EDGE = 0.33f;
    private static final float TOP_EDGE_IN_HOT_EDGE_MOVE_END = 0.1f;
    private int mFlagOfWidthOrHeightEdge = 0;
    protected boolean mMoveEnd;
    protected boolean mMoveToEdge;
    protected int mStartOffsetX;
    protected int mStartOffsetY;
    protected ZoomBaseState mState;
    protected ZoomDecorPointerHelper mZoomDecorPointerHelper;
    protected ZoomPhysicalDragManager mZoomPhysicalDragManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.zoom.pointerhandler.ZoomBasePointerHandler$2, reason: invalid class name */
    class AnonymousClass2 extends AnimatorListenerAdapter {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationCancel$1() {
            ZoomBasePointerHandler.this.mState.getZoomStateManager().exitZoom();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationEnd$0() {
            ZoomBasePointerHandler.this.mState.getZoomStateManager().exitZoom();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ShellExecutor mainExecutor = ZoomBasePointerHandler.this.mState.getZoomStateManager().getMainExecutor();
            ZoomBasePointerHandler$2$$ExternalSyntheticLambda0 zoomBasePointerHandler$2$$ExternalSyntheticLambda0 = new ZoomBasePointerHandler$2$$ExternalSyntheticLambda0(1);
            zoomBasePointerHandler$2$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            mainExecutor.execute(zoomBasePointerHandler$2$$ExternalSyntheticLambda0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ShellExecutor mainExecutor = ZoomBasePointerHandler.this.mState.getZoomStateManager().getMainExecutor();
            ZoomBasePointerHandler$2$$ExternalSyntheticLambda0 zoomBasePointerHandler$2$$ExternalSyntheticLambda0 = new ZoomBasePointerHandler$2$$ExternalSyntheticLambda0(0);
            zoomBasePointerHandler$2$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            mainExecutor.execute(zoomBasePointerHandler$2$$ExternalSyntheticLambda0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            LogD.d("ZoomPointerHandler", "gesture close mini animation started");
        }
    }

    public ZoomBasePointerHandler(ZoomBaseState zoomBaseState) {
        this.mState = zoomBaseState;
        this.mZoomDecorPointerHelper = zoomBaseState.getZoomStateManager().getZoomDecorPointerHelper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$floatOrExitZoomIfNeed$1(int i, int i2) {
        this.mState.getZoomStateManager().floatZoom(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$floatZoomIfNeed$0(int i, int i2) {
        this.mState.getZoomStateManager().floatZoom(i, i2);
    }

    public void calculateAndUpdateSurface(int i, int i2) {
        Rect currentScaleRect = this.mState.getCurrentScaleRect();
        float currentScale = this.mState.getCurrentScale();
        currentScaleRect.offsetTo(i, i2);
        this.mState.setZoomPositionInfo(new ZoomPositionInfo(currentScaleRect, currentScale));
        this.mState.updateSurfacePosition();
    }

    public void calibrationPosition(int i, int i2, boolean z) {
        int topLimitInZoom = ZoomParameterHelper.getInstance().getTopLimitInZoom();
        if (z) {
            topLimitInZoom = ZoomParameterHelper.getInstance().getTopBottomLimitInMini();
        }
        if (i2 >= topLimitInZoom || !this.mMoveEnd) {
            return;
        }
        calculateAndUpdateSurface(i, topLimitInZoom);
        LogD.d("ZoomPointerHandler", "calibration position coordinates x:" + i + " y:" + i2);
    }

    public void clearState() {
    }

    public void exitZoom(boolean z) {
        Rect currentScaleRect = this.mState.getCurrentScaleRect();
        final int i = currentScaleRect.left;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(currentScaleRect.top, -currentScaleRect.height());
        valueAnimatorOfInt.setDuration(z ? 100L : (int) Math.abs((r0 - r2) / CLOSE_ANIM_TIME_COEFFICIENT));
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.zoom.pointerhandler.ZoomBasePointerHandler.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ZoomBasePointerHandler.this.calculateAndUpdateSurface(i, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        valueAnimatorOfInt.addListener(new AnonymousClass2());
        valueAnimatorOfInt.start();
    }

    public void floatOrExitZoomIfNeed(int i, int i2) {
        if (this.mMoveToEdge && this.mMoveEnd) {
            this.mZoomPhysicalDragManager.stopPhysicsAnimation();
            int i3 = this.mFlagOfWidthOrHeightEdge;
            if (i3 != 1) {
                if (i3 == 2) {
                    exitZoom(true);
                    return;
                }
                return;
            }
            ShellExecutor mainExecutor = this.mState.getZoomStateManager().getMainExecutor();
            ZoomBasePointerHandler$$ExternalSyntheticLambda0 zoomBasePointerHandler$$ExternalSyntheticLambda0 = new ZoomBasePointerHandler$$ExternalSyntheticLambda0(0);
            zoomBasePointerHandler$$ExternalSyntheticLambda0.f$0 = this;
            zoomBasePointerHandler$$ExternalSyntheticLambda0.f$1 = i;
            zoomBasePointerHandler$$ExternalSyntheticLambda0.f$2 = i2;
            VarHandle.storeStoreFence();
            mainExecutor.execute(zoomBasePointerHandler$$ExternalSyntheticLambda0);
        }
    }

    public void floatZoomIfNeed(int i, int i2) {
        int i3 = 1;
        if (this.mMoveToEdge) {
            this.mMoveToEdge = !this.mState.getZoomStateManager().getLastDragToSplit();
        }
        if (this.mMoveToEdge && this.mMoveEnd) {
            this.mZoomPhysicalDragManager.stopPhysicsAnimation();
            ShellExecutor mainExecutor = this.mState.getZoomStateManager().getMainExecutor();
            ZoomBasePointerHandler$$ExternalSyntheticLambda0 zoomBasePointerHandler$$ExternalSyntheticLambda0 = new ZoomBasePointerHandler$$ExternalSyntheticLambda0(i3);
            zoomBasePointerHandler$$ExternalSyntheticLambda0.f$0 = this;
            zoomBasePointerHandler$$ExternalSyntheticLambda0.f$1 = i;
            zoomBasePointerHandler$$ExternalSyntheticLambda0.f$2 = i2;
            VarHandle.storeStoreFence();
            mainExecutor.execute(zoomBasePointerHandler$$ExternalSyntheticLambda0);
        }
    }

    public boolean isMoveToEdge(int i, int i2, boolean z) {
        int screenWidth = ZoomDisplayController.getInstance().getScreenWidth();
        float density = ZoomDisplayController.getInstance().getDensity();
        Rect currentScaleRect = this.mState.getCurrentScaleRect();
        int iWidth = (int) (currentScaleRect.width() * 0.1f);
        int iWidth2 = screenWidth - ((int) (currentScaleRect.width() * RIGHT_EDGE_IN_HOT_EDGE));
        int iDip2px = ZoomUtil.dip2px(density, 40.0f);
        boolean z2 = (i < iDip2px && currentScaleRect.left < iWidth) || (i > screenWidth - iDip2px && currentScaleRect.left > iWidth2);
        if (!z) {
            return z2;
        }
        if (z2) {
            this.mFlagOfWidthOrHeightEdge = 1;
            return z2;
        }
        boolean z3 = ((float) currentScaleRect.top) < ((float) (-currentScaleRect.height())) * 0.33f;
        if (z3) {
            this.mFlagOfWidthOrHeightEdge = 2;
        }
        return z3;
    }

    public boolean isOutOfScreenHeight() {
        return this.mState.getCurrentScaleRect().top < ((int) (-(((float) this.mState.getCurrentScaleRect().height()) * 0.1f)));
    }

    public boolean isOutOfScreenWidth() {
        int screenWidth = ZoomDisplayController.getInstance().getScreenWidth();
        int i = (int) (-(r4.width() * 0.5f));
        int iWidth = screenWidth - ((int) (r4.width() * 0.5f));
        int i2 = this.mState.getCurrentScaleRect().left;
        return i2 < i || i2 > iWidth;
    }

    @Override // com.oplus.zoom.pointerhandler.ZoomDecorPointerHelper.InputHandler
    public boolean onInputEvent(MotionEvent motionEvent, int i) {
        return false;
    }

    @Override // com.oplus.zoom.pointerhandler.ZoomPhysicalDragManager.PhysicalAnimatorObserver
    public void onMoving(float f, float f2) {
    }

    @Override // com.oplus.zoom.pointerhandler.ZoomPhysicalDragManager.PhysicalAnimatorObserver
    public void onSteady(float f, float f2) {
    }

    public void performHapticFeedbackIfNeed(int i, int i2, boolean z, boolean z2) {
        boolean zIsOutOfScreenWidth;
        if (z2) {
            this.mFlagOfWidthOrHeightEdge = 0;
            if (z) {
                if (isOutOfScreenWidth()) {
                    this.mFlagOfWidthOrHeightEdge = 1;
                } else if (isOutOfScreenHeight()) {
                    this.mFlagOfWidthOrHeightEdge = 2;
                } else {
                    zIsOutOfScreenWidth = false;
                }
                zIsOutOfScreenWidth = true;
            } else {
                zIsOutOfScreenWidth = isMoveToEdge(i, i2, true);
            }
        } else {
            zIsOutOfScreenWidth = z ? isOutOfScreenWidth() : isMoveToEdge(i, i2, false);
        }
        if (!zIsOutOfScreenWidth || this.mState.getZoomStateManager().isUnSupportSwitchToFloat()) {
            this.mMoveToEdge = false;
            return;
        }
        if (this.mMoveToEdge) {
            return;
        }
        this.mMoveToEdge = true;
        if (ReflectionHelper.FlexibleWindowManager_isSupportPocketStudio(this.mState.getContext()) && this.mState.getZoomStateManager().getLastDragToSplit()) {
            return;
        }
        LogD.d("ZoomPointerHandler", "performHapticFeedback");
        ZoomUtil.performHapticFeedback(this.mState.getContext(), 0, true);
    }
}
