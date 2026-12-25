package com.android.systemui.shade;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.qs.ISysUiCustom;
import com.android.systemui.shade.NotificationPanelViewController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationPanelView extends FrameLayout {
    public final Paint mAlphaPaint;
    public int mCurrentPanelAlpha;
    public boolean mDozing;
    public IKeyguardStyleClockController mKeyguardStyleClockController;
    public float mLastLiveClockRedrawAlpha;
    public RtlChangeListener mRtlChangeListener;
    public final ISysUiCustom mSysUiCustom;
    public NotificationPanelViewController.TouchHandler mTouchHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface ChildDrawingOrderProvider {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface OnConfigurationChangedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface RtlChangeListener {
    }

    public NotificationPanelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.mAlphaPaint = paint;
        this.mLastLiveClockRedrawAlpha = -1.0f;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(true);
        ISysUiCustom iSysUiCustom = (ISysUiCustom) DependencyEx.sDependency.getDependency(ISysUiCustom.class);
        this.mSysUiCustom = iSysUiCustom;
        if (iSysUiCustom == null || !iSysUiCustom.usingSysUiCustom()) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY));
        }
        setBackgroundColor(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
            ISysUiCustom iSysUiCustom = this.mSysUiCustom;
            if ((iSysUiCustom == null || !iSysUiCustom.usingSysUiCustom()) && this.mCurrentPanelAlpha != 255) {
                canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.mAlphaPaint);
            }
        } catch (IllegalStateException e) {
            LogUtil.e(LogUtil.TAG_NOTIFICATION, "NotificationPanelView", "RenderNode recording re-entry in dispatchDraw, skipping frame: " + e.getMessage(), e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.mTouchHandler.dispatchCustomTouchEvent(motionEvent);
        return TouchLogger.logDispatchTouch("NPV", motionEvent, super.dispatchTouchEvent(motionEvent));
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    public ChildDrawingOrderProvider getChildDrawingOrderProvider() {
        return null;
    }

    public float getCurrentPanelAlpha() {
        return this.mCurrentPanelAlpha;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return !this.mDozing;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        OplusKeyguardDependencyEx oplusKeyguardDependencyEx = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class);
        if (oplusKeyguardDependencyEx != null) {
            this.mKeyguardStyleClockController = oplusKeyguardDependencyEx.getKeyguardStyleClockController();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.mKeyguardStyleClockController = null;
        this.mLastLiveClockRedrawAlpha = -1.0f;
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.mTouchHandler.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        RtlChangeListener rtlChangeListener = this.mRtlChangeListener;
        if (rtlChangeListener != null) {
            NotificationPanelViewController notificationPanelViewController = ((NotificationPanelViewController$$ExternalSyntheticLambda3) rtlChangeListener).f$0;
            if (i != notificationPanelViewController.mOldLayoutDirection) {
                notificationPanelViewController.mOldLayoutDirection = i;
            }
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if ((f == 0.0f || f == 1.0f) && f != getAlpha() && LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationPanelView", "setAlpha:" + f);
        }
        super.setAlpha(f);
        float transitionAlpha = getTransitionAlpha() * getAlpha();
        IKeyguardStyleClockController iKeyguardStyleClockController = this.mKeyguardStyleClockController;
        if (iKeyguardStyleClockController == null || transitionAlpha == this.mLastLiveClockRedrawAlpha) {
            return;
        }
        this.mLastLiveClockRedrawAlpha = transitionAlpha;
        iKeyguardStyleClockController.requestLiveClockMirrorRedraw();
    }

    public void setChildDrawingOrderProvider(ChildDrawingOrderProvider childDrawingOrderProvider) {
        if (childDrawingOrderProvider != null) {
            setChildrenDrawingOrderEnabled(childDrawingOrderProvider != null);
            invalidate();
        }
    }

    public void setDozing(boolean z) {
        this.mDozing = z;
    }

    public void setOnConfigurationChangedListener(OnConfigurationChangedListener onConfigurationChangedListener) {
    }

    public void setOnTouchListener(NotificationPanelViewController.TouchHandler touchHandler) {
        setOnTouchListener((View.OnTouchListener) touchHandler);
        this.mTouchHandler = touchHandler;
    }

    public void setPanelAlphaInternal(float f) {
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("alpha:");
            sb.append(f);
            sb.append(" mCurrentPanelAlpha:");
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mCurrentPanelAlpha, LogUtil.TAG_NOTIFICATION, "NotificationPanelView", sb);
        }
        this.mCurrentPanelAlpha = (int) f;
        ISysUiCustom iSysUiCustom = this.mSysUiCustom;
        if (iSysUiCustom != null && iSysUiCustom.usingSysUiCustom()) {
            setAlpha(f / 255.0f);
        } else {
            this.mAlphaPaint.setARGB(this.mCurrentPanelAlpha, 255, 255, 255);
            invalidate();
        }
    }

    public void setRtlChangeListener(RtlChangeListener rtlChangeListener) {
        this.mRtlChangeListener = rtlChangeListener;
    }

    @Override // android.view.View
    public void setTransitionAlpha(float f) {
        if ((f == 0.0f || f == 1.0f) && f != getTransitionAlpha() && LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationPanelView", "setTransitionAlpha:" + f);
        }
        super.setTransitionAlpha(f);
        float transitionAlpha = getTransitionAlpha() * getAlpha();
        IKeyguardStyleClockController iKeyguardStyleClockController = this.mKeyguardStyleClockController;
        if (iKeyguardStyleClockController == null || transitionAlpha == this.mLastLiveClockRedrawAlpha) {
            return;
        }
        this.mLastLiveClockRedrawAlpha = transitionAlpha;
        iKeyguardStyleClockController.requestLiveClockMirrorRedraw();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility() && LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "setVisibility:", LogUtil.TAG_NOTIFICATION, "NotificationPanelView");
        }
        super.setVisibility(i);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
