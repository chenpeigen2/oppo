package com.oplus.systemui.util;

import android.content.Context;
import android.view.VelocityTracker;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKgdSwipeUpTouchProgressTracker {
    private static final Companion Companion = new Companion();
    private static final String TAG = "OplusKgdSwipeUpTouchProgressTracker";
    public boolean active;
    private final Context context;
    public float currentProgress;
    public float maxDistance;
    private final Function2 onProgressChanged;
    public float touchDownY;
    private VelocityTracker velocityTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusKgdSwipeUpTouchProgressTracker(Context context, Function2 function2) {
        this.context = context;
        this.onProgressChanged = function2;
    }

    public static float computeEasedProgressFromY(float f, float f2, float f3) {
        float f4 = f - f2;
        if (f3 <= 0.0f || f4 <= 0.0f) {
            return 0.0f;
        }
        if (f4 / f3 >= 1.0f) {
            return 1.0f;
        }
        return (float) Math.sin(RangesKt___RangesKt.coerceIn(r1, 0.0f, 1.0f) * 1.5707964f);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float onTouchEvent(android.view.MotionEvent r6, boolean r7) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Laa
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 1000(0x3e8, float:1.401E-42)
            if (r0 == r1) goto L57
            r1 = 2
            if (r0 == r1) goto L16
            r1 = 3
            if (r0 == r1) goto L57
            goto Lc4
        L16:
            boolean r7 = r5.active
            if (r7 != 0) goto L1d
            float r5 = r5.currentProgress
            return r5
        L1d:
            android.view.VelocityTracker r7 = r5.velocityTracker
            if (r7 == 0) goto L24
            r7.addMovement(r6)
        L24:
            android.view.VelocityTracker r7 = r5.velocityTracker
            if (r7 == 0) goto L2b
            r7.computeCurrentVelocity(r4)
        L2b:
            float r7 = r5.touchDownY
            float r6 = r6.getY()
            float r0 = r5.maxDistance
            float r6 = computeEasedProgressFromY(r7, r6, r0)
            android.view.VelocityTracker r7 = r5.velocityTracker
            if (r7 == 0) goto L40
            float r7 = r7.getYVelocity()
            goto L41
        L40:
            r7 = r2
        L41:
            float r6 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r6, r2, r3)
            r5.currentProgress = r6
            kotlin.jvm.functions.Function2 r0 = r5.onProgressChanged
            if (r0 == 0) goto Lc4
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            r0.invoke(r6, r7)
            goto Lc4
        L57:
            boolean r0 = r5.active
            if (r0 != 0) goto L5e
            float r5 = r5.currentProgress
            return r5
        L5e:
            if (r7 != 0) goto L63
            float r5 = r5.currentProgress
            return r5
        L63:
            android.view.VelocityTracker r7 = r5.velocityTracker
            if (r7 == 0) goto L6a
            r7.addMovement(r6)
        L6a:
            android.view.VelocityTracker r7 = r5.velocityTracker
            if (r7 == 0) goto L71
            r7.computeCurrentVelocity(r4)
        L71:
            float r7 = r5.touchDownY
            float r6 = r6.getY()
            float r0 = r5.maxDistance
            float r6 = computeEasedProgressFromY(r7, r6, r0)
            android.view.VelocityTracker r7 = r5.velocityTracker
            if (r7 == 0) goto L86
            float r7 = r7.getYVelocity()
            goto L87
        L86:
            r7 = r2
        L87:
            float r6 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r6, r2, r3)
            r5.currentProgress = r6
            kotlin.jvm.functions.Function2 r0 = r5.onProgressChanged
            if (r0 == 0) goto L9c
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            r0.invoke(r6, r7)
        L9c:
            android.view.VelocityTracker r6 = r5.velocityTracker
            if (r6 == 0) goto La3
            r6.recycle()
        La3:
            r6 = 0
            r5.velocityTracker = r6
            r6 = 0
            r5.active = r6
            goto Lc4
        Laa:
            r5.active = r1
            float r7 = r6.getY()
            r5.touchDownY = r7
            r5.currentProgress = r2
            android.view.VelocityTracker r7 = r5.velocityTracker
            if (r7 == 0) goto Lbb
            r7.recycle()
        Lbb:
            android.view.VelocityTracker r7 = android.view.VelocityTracker.obtain()
            r7.addMovement(r6)
            r5.velocityTracker = r7
        Lc4:
            float r5 = r5.currentProgress
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.util.OplusKgdSwipeUpTouchProgressTracker.onTouchEvent(android.view.MotionEvent, boolean):float");
    }

    public final void reset() {
        this.active = false;
        this.currentProgress = 0.0f;
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.velocityTracker = null;
    }

    public final void setMaxDistance(float f) {
        this.maxDistance = f;
    }
}
