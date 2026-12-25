package androidx.dynamicanimation.animation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AnimationHandler$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AnimationHandler f$0;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r11 = this;
            androidx.dynamicanimation.animation.AnimationHandler r11 = r11.f$0
            androidx.dynamicanimation.animation.AnimationHandler$AnimationCallbackDispatcher r11 = r11.mCallbackDispatcher
            androidx.dynamicanimation.animation.AnimationHandler r11 = r11.this$0
            long r0 = android.os.SystemClock.uptimeMillis()
            long r2 = android.os.SystemClock.uptimeMillis()
            r4 = 0
            r5 = r4
        L10:
            java.util.ArrayList r6 = r11.mAnimationCallbacks
            int r6 = r6.size()
            if (r5 >= r6) goto L82
            java.util.ArrayList r6 = r11.mAnimationCallbacks
            java.lang.Object r6 = r6.get(r5)
            androidx.dynamicanimation.animation.DynamicAnimation r6 = (androidx.dynamicanimation.animation.DynamicAnimation) r6
            if (r6 != 0) goto L23
            goto L7f
        L23:
            androidx.collection.SimpleArrayMap r7 = r11.mDelayedCallbackStartTime
            java.lang.Object r8 = r7.get(r6)
            java.lang.Long r8 = (java.lang.Long) r8
            if (r8 != 0) goto L2e
            goto L39
        L2e:
            long r8 = r8.longValue()
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 >= 0) goto L7f
            r7.remove(r6)
        L39:
            long r7 = r6.mLastFrameTime
            r9 = 0
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 != 0) goto L49
            r6.mLastFrameTime = r0
            float r7 = r6.mValue
            r6.setPropertyValue(r7)
            goto L7f
        L49:
            long r7 = r0 - r7
            r6.mLastFrameTime = r0
            androidx.dynamicanimation.animation.AnimationHandler r9 = r6.getAnimationHandler()
            float r9 = r9.getDurationScale()
            r10 = 0
            int r10 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r10 != 0) goto L5e
            r7 = 2147483647(0x7fffffff, double:1.060997895E-314)
            goto L61
        L5e:
            float r7 = (float) r7
            float r7 = r7 / r9
            long r7 = (long) r7
        L61:
            boolean r7 = r6.updateValueAndVelocity(r7)
            float r8 = r6.mValue
            float r9 = r6.mMaxValue
            float r8 = java.lang.Math.min(r8, r9)
            r6.mValue = r8
            float r9 = r6.mMinValue
            float r8 = java.lang.Math.max(r8, r9)
            r6.mValue = r8
            r6.setPropertyValue(r8)
            if (r7 == 0) goto L7f
            r6.endAnimationInternal(r4)
        L7f:
            int r5 = r5 + 1
            goto L10
        L82:
            boolean r0 = r11.mListDirty
            if (r0 == 0) goto Lb4
            java.util.ArrayList r0 = r11.mAnimationCallbacks
            int r0 = r0.size()
            int r0 = r0 + (-1)
        L8e:
            java.util.ArrayList r1 = r11.mAnimationCallbacks
            if (r0 < 0) goto La0
            java.lang.Object r1 = r1.get(r0)
            if (r1 != 0) goto L9d
            java.util.ArrayList r1 = r11.mAnimationCallbacks
            r1.remove(r0)
        L9d:
            int r0 = r0 + (-1)
            goto L8e
        La0:
            int r0 = r1.size()
            if (r0 != 0) goto Lb2
            androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackScheduler16 r0 = r11.mDurationScaleChangeListener
            java.lang.Object r1 = r0.mChoreographer
            androidx.dynamicanimation.animation.AnimationHandler$DurationScaleChangeListener33$$ExternalSyntheticLambda0 r1 = (androidx.dynamicanimation.animation.AnimationHandler$DurationScaleChangeListener33$$ExternalSyntheticLambda0) r1
            android.animation.ValueAnimator.unregisterDurationScaleChangeListener(r1)
            r1 = 0
            r0.mChoreographer = r1
        Lb2:
            r11.mListDirty = r4
        Lb4:
            java.util.ArrayList r0 = r11.mAnimationCallbacks
            int r0 = r0.size()
            if (r0 <= 0) goto Lc3
            androidx.dynamicanimation.animation.FrameCallbackScheduler r0 = r11.mScheduler
            androidx.dynamicanimation.animation.AnimationHandler$$ExternalSyntheticLambda0 r11 = r11.mRunnable
            r0.postFrameCallback(r11)
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.AnimationHandler$$ExternalSyntheticLambda0.run():void");
    }
}
