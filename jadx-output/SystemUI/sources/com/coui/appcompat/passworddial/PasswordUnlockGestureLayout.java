package com.coui.appcompat.passworddial;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordUnlockGestureLayout extends FrameLayout {
    public boolean deferPanelGesture;
    private DialGestureDeferPolicy dialGesturePolicy;
    public float downRawX;
    public float downRawY;
    public boolean gestureActive;
    public boolean gestureDecided;
    public boolean isTouchSwipeChainEnabled;
    private MotionEvent pendingDown;
    private View.OnTouchListener touchBridge;
    public final int touchSlop;

    public PasswordUnlockGestureLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        setClipChildren(false);
        setClipToPadding(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0109  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.PasswordUnlockGestureLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final DialGestureDeferPolicy getDialGesturePolicy() {
        return this.dialGesturePolicy;
    }

    public final View.OnTouchListener getTouchBridge() {
        return this.touchBridge;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.gestureActive = false;
        this.gestureDecided = false;
        this.deferPanelGesture = false;
        MotionEvent motionEvent = this.pendingDown;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.pendingDown = null;
        this.touchBridge = null;
        this.dialGesturePolicy = null;
        super.onDetachedFromWindow();
    }

    public final void setDialGesturePolicy(DialGestureDeferPolicy dialGestureDeferPolicy) {
        this.dialGesturePolicy = dialGestureDeferPolicy;
    }

    public final void setTouchBridge(View.OnTouchListener onTouchListener) {
        this.touchBridge = onTouchListener;
    }

    public final void setTouchSwipeChainEnabled(boolean z) {
        this.isTouchSwipeChainEnabled = z;
    }

    public PasswordUnlockGestureLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ PasswordUnlockGestureLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public PasswordUnlockGestureLayout(Context context) {
        this(context, null, 0, 6, null);
    }
}
