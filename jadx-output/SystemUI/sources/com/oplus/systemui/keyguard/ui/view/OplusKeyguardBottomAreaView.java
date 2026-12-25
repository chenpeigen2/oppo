package com.oplus.systemui.keyguard.ui.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.android.systemui.Gefingerpoken;
import com.oplus.systemui.common.manager.OplusKeyguardOrientationManager;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardBottomAreaView extends FrameLayout {
    public boolean isOrientationCallbackRegistered;
    private OplusKeyguardOrientationManager.OrientationAnimationListener orientationListener;
    private OplusKeyguardOrientationManager orientationManager;
    private Gefingerpoken touchHandler;

    public /* synthetic */ OplusKeyguardBottomAreaView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public final Gefingerpoken getTouchHandler() {
        return this.touchHandler;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        OplusKeyguardOrientationManager.OrientationAnimationListener orientationAnimationListener;
        super.onAttachedToWindow();
        OplusKeyguardOrientationManager oplusKeyguardOrientationManager = this.orientationManager;
        if (oplusKeyguardOrientationManager == null || (orientationAnimationListener = this.orientationListener) == null) {
            return;
        }
        oplusKeyguardOrientationManager.registerCallback(orientationAnimationListener);
        this.isOrientationCallbackRegistered = true;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        OplusKeyguardOrientationManager oplusKeyguardOrientationManager;
        OplusKeyguardOrientationManager.OrientationAnimationListener orientationAnimationListener;
        super.onDetachedFromWindow();
        if (!this.isOrientationCallbackRegistered || (oplusKeyguardOrientationManager = this.orientationManager) == null || (orientationAnimationListener = this.orientationListener) == null) {
            return;
        }
        orientationAnimationListener.onAppearAnimationCancel();
        oplusKeyguardOrientationManager.unregisterCallback(orientationAnimationListener);
        this.isOrientationCallbackRegistered = false;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Gefingerpoken gefingerpoken = this.touchHandler;
        if (gefingerpoken != null) {
            return gefingerpoken.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final void setOrientationCallback(OplusKeyguardOrientationManager oplusKeyguardOrientationManager, OplusKeyguardOrientationManager.OrientationAnimationListener orientationAnimationListener) {
        OplusKeyguardOrientationManager oplusKeyguardOrientationManager2;
        OplusKeyguardOrientationManager.OrientationAnimationListener orientationAnimationListener2;
        OplusKeyguardOrientationManager oplusKeyguardOrientationManager3;
        OplusKeyguardOrientationManager.OrientationAnimationListener orientationAnimationListener3;
        if (this.orientationManager == oplusKeyguardOrientationManager && this.orientationListener == orientationAnimationListener) {
            return;
        }
        if (isAttachedToWindow() && this.isOrientationCallbackRegistered && (oplusKeyguardOrientationManager3 = this.orientationManager) != null && (orientationAnimationListener3 = this.orientationListener) != null) {
            orientationAnimationListener3.onAppearAnimationCancel();
            oplusKeyguardOrientationManager3.unregisterCallback(orientationAnimationListener3);
            this.isOrientationCallbackRegistered = false;
        }
        this.orientationManager = oplusKeyguardOrientationManager;
        this.orientationListener = orientationAnimationListener;
        if (!isAttachedToWindow() || (oplusKeyguardOrientationManager2 = this.orientationManager) == null || (orientationAnimationListener2 = this.orientationListener) == null) {
            return;
        }
        oplusKeyguardOrientationManager2.registerCallback(orientationAnimationListener2);
        this.isOrientationCallbackRegistered = true;
    }

    public final void setTouchHandler(Gefingerpoken gefingerpoken) {
        this.touchHandler = gefingerpoken;
    }

    public OplusKeyguardBottomAreaView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OplusKeyguardBottomAreaView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public OplusKeyguardBottomAreaView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public OplusKeyguardBottomAreaView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
