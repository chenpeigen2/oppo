package com.android.keyguard;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusLegacyLockIconViewController$$ExternalSyntheticLambda6 implements View.OnTouchListener {
    public /* synthetic */ OplusLegacyLockIconViewController f$0;

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0049, code lost:
    
        if (r2 != 10) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004c  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            r12 = this;
            com.android.keyguard.OplusLegacyLockIconViewController r12 = r12.f$0
            long r0 = r12.mLongPressTimeout
            com.android.systemui.util.concurrency.DelayableExecutor r13 = r12.mExecutor
            com.android.keyguard.OplusLockIconViewControllerEx r2 = r12.mOplusLockIconViewController
            r2.getClass()
            boolean r2 = r2 instanceof com.oplus.keyguard.OplusLockIconViewControllerExImpl
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L12
            goto L20
        L12:
            boolean r2 = r12.mIsBouncerShowing
            if (r2 == 0) goto L17
            goto L20
        L17:
            boolean r2 = r12.mUdfpsSupported
            if (r2 != 0) goto L22
            boolean r2 = r12.mShowUnlockIcon
            if (r2 == 0) goto L20
            goto L22
        L20:
            r2 = r3
            goto L2c
        L22:
            int r2 = r14.getActionMasked()
            if (r2 != 0) goto L2a
            r2 = r4
            goto L2c
        L2a:
            boolean r2 = r12.mDownDetected
        L2c:
            if (r2 != 0) goto L32
            r12.cancelTouches()
            return r3
        L32:
            int r2 = r14.getActionMasked()
            if (r2 == 0) goto L9d
            if (r2 == r4) goto L99
            r5 = 2
            if (r2 == r5) goto L4c
            r6 = 3
            if (r2 == r6) goto L99
            r6 = 7
            if (r2 == r6) goto L4c
            r5 = 9
            if (r2 == r5) goto L9d
            r13 = 10
            if (r2 == r13) goto L99
            goto L98
        L4c:
            android.view.VelocityTracker r2 = r12.mVelocityTracker
            r2.addMovement(r14)
            android.view.VelocityTracker r2 = r12.mVelocityTracker
            r6 = 1000(0x3e8, float:1.401E-42)
            r2.computeCurrentVelocity(r6)
            android.view.VelocityTracker r2 = r12.mVelocityTracker
            int r6 = r12.mActivePointerId
            float r7 = r2.getXVelocity(r6)
            float r2 = r2.getYVelocity(r6)
            double r6 = (double) r7
            r8 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r6 = java.lang.Math.pow(r6, r8)
            double r10 = (double) r2
            double r8 = java.lang.Math.pow(r10, r8)
            double r8 = r8 + r6
            double r6 = java.lang.Math.sqrt(r8)
            float r2 = (float) r6
            int r14 = r14.getClassification()
            if (r14 == r5) goto L98
            r14 = 1144750080(0x443b8000, float:750.0)
            int r14 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r14 <= 0) goto L98
            com.android.systemui.util.concurrency.ExecutorImpl$ExecutionToken r14 = r12.mLongPressCancelRunnable
            r14.run()
            com.android.keyguard.OplusLegacyLockIconViewController$$ExternalSyntheticLambda7 r14 = new com.android.keyguard.OplusLegacyLockIconViewController$$ExternalSyntheticLambda7
            r14.<init>(r3)
            r14.f$0 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.util.concurrency.ExecutorImpl$ExecutionToken r13 = r13.executeDelayed(r14, r0)
            r12.mLongPressCancelRunnable = r13
        L98:
            return r4
        L99:
            r12.cancelTouches()
            return r4
        L9d:
            boolean r2 = r12.mDownDetected
            if (r2 != 0) goto Lac
            android.view.accessibility.AccessibilityManager r2 = r12.mAccessibilityManager
            boolean r2 = r2.isTouchExplorationEnabled()
            if (r2 == 0) goto Lac
            r12.vibrateOnTouchExploration()
        Lac:
            int r2 = r14.getPointerId(r3)
            r12.mActivePointerId = r2
            android.view.VelocityTracker r2 = r12.mVelocityTracker
            if (r2 != 0) goto Lbd
            android.view.VelocityTracker r2 = android.view.VelocityTracker.obtain()
            r12.mVelocityTracker = r2
            goto Lc0
        Lbd:
            r2.clear()
        Lc0:
            android.view.VelocityTracker r2 = r12.mVelocityTracker
            r2.addMovement(r14)
            r12.mDownDetected = r4
            com.android.keyguard.OplusLegacyLockIconViewController$$ExternalSyntheticLambda7 r14 = new com.android.keyguard.OplusLegacyLockIconViewController$$ExternalSyntheticLambda7
            r14.<init>(r3)
            r14.f$0 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.util.concurrency.ExecutorImpl$ExecutionToken r13 = r13.executeDelayed(r14, r0)
            r12.mLongPressCancelRunnable = r13
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.OplusLegacyLockIconViewController$$ExternalSyntheticLambda6.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
