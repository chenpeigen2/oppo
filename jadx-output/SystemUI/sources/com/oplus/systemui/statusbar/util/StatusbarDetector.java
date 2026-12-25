package com.oplus.systemui.statusbar.util;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusbarDetector {
    public static final Companion Companion = new Companion();
    private MotionEvent downEvent;
    public float downX;
    public float downY;
    private final Handler handler;
    private final OnGestureListener listener;
    private final Runnable longPressRunnable;
    public final int touchSlop;
    public boolean tracking;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnGestureListener {
        void onLongPress(MotionEvent motionEvent);
    }

    public StatusbarDetector(Context context, OnGestureListener onGestureListener, Handler handler) {
        this.listener = onGestureListener;
        this.handler = handler;
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        StatusbarDetector$longPressRunnable$1 statusbarDetector$longPressRunnable$1 = new StatusbarDetector$longPressRunnable$1();
        statusbarDetector$longPressRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.longPressRunnable = statusbarDetector$longPressRunnable$1;
    }

    public final void cancel() {
        this.handler.removeCallbacks(this.longPressRunnable);
        this.tracking = false;
        MotionEvent motionEvent = this.downEvent;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.downEvent = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
    
        if (r0 != 5) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r0 = r5.getActionMasked()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L44
            if (r0 == r2) goto L40
            r2 = 2
            if (r0 == r2) goto L14
            r5 = 3
            if (r0 == r5) goto L40
            r5 = 5
            if (r0 == r5) goto L40
            goto L3b
        L14:
            boolean r0 = r4.tracking
            if (r0 != 0) goto L19
            goto L3b
        L19:
            float r0 = r5.getX()
            float r2 = r4.downX
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            int r2 = r4.touchSlop
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L3c
            float r5 = r5.getY()
            float r0 = r4.downY
            float r5 = r5 - r0
            float r5 = java.lang.Math.abs(r5)
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 <= 0) goto L3b
            goto L3c
        L3b:
            return r1
        L3c:
            r4.cancel()
            return r1
        L40:
            r4.cancel()
            return r1
        L44:
            r4.cancel()
            float r0 = r5.getX()
            r4.downX = r0
            float r0 = r5.getY()
            r4.downY = r0
            r4.tracking = r2
            android.view.MotionEvent r5 = android.view.MotionEvent.obtain(r5)
            r4.downEvent = r5
            android.os.Handler r5 = r4.handler
            java.lang.Runnable r4 = r4.longPressRunnable
            r2 = 800(0x320, double:3.953E-321)
            r5.postDelayed(r4, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.util.StatusbarDetector.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
