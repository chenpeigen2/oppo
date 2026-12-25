package com.effects.lingguang.sysfx;

import android.animation.AnimatorSet;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SysFXAnimatorSet {
    String TAG = "Lingguang::SysFXAnimatorSet";
    public AnimatorSet mAnimatorSet = new AnimatorSet();

    public void release() {
        this.mAnimatorSet.removeAllListeners();
        this.mAnimatorSet.cancel();
        this.mAnimatorSet = null;
    }

    public void reset() {
        release();
        this.mAnimatorSet = new AnimatorSet();
    }

    public void setCurrentFraction(float f, boolean z) {
        long totalDuration = this.mAnimatorSet.getTotalDuration();
        if (totalDuration == -1) {
            Log.e(this.TAG, "Can't set fraction on an animatorset with infinite durations. Is an animation set to repeat infinitely?");
            return;
        }
        if (this.mAnimatorSet.isStarted()) {
            AnimatorSet animatorSet = this.mAnimatorSet;
            if (z) {
                animatorSet.start();
            } else {
                animatorSet.pause();
            }
        }
        String str = this.TAG;
        StringBuilder sb = new StringBuilder("Set current playtime ");
        float f2 = f * totalDuration;
        sb.append(f2);
        sb.append(" with total duration ");
        sb.append(totalDuration);
        Log.i(str, sb.toString());
        this.mAnimatorSet.setCurrentPlayTime((long) f2);
    }
}
