package com.oplus.systemui.keyguard.frontcamera.animator;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AsyncValueAnimatorManager {
    public List mAnimatorList;
    public long mCurrentTime;
    public long mEndTime;
    public long mStartTime;
    public long mTotalTime;

    public long getCurrentPlayTime() {
        return this.mCurrentTime - this.mStartTime;
    }

    public long getCurrentTime() {
        return this.mCurrentTime;
    }

    public final void playTogether(AsyncValueAnimator[] asyncValueAnimatorArr) {
        if (asyncValueAnimatorArr == null || asyncValueAnimatorArr.length == 0) {
            return;
        }
        this.mAnimatorList.clear();
        for (AsyncValueAnimator asyncValueAnimator : asyncValueAnimatorArr) {
            if (asyncValueAnimator != null) {
                this.mAnimatorList.add(asyncValueAnimator);
            }
        }
        long jMax = 0;
        for (int i = 0; i < ((ArrayList) this.mAnimatorList).size(); i++) {
            AsyncValueAnimator asyncValueAnimator2 = (AsyncValueAnimator) ((ArrayList) this.mAnimatorList).get(i);
            jMax = Math.max(jMax, asyncValueAnimator2.getStartDelay() + asyncValueAnimator2.getDuration());
        }
        this.mTotalTime = jMax;
        List list = this.mAnimatorList;
        if (list == null || ((ArrayList) list).size() == 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mStartTime = jElapsedRealtime;
        this.mEndTime = jElapsedRealtime + this.mTotalTime;
    }
}
