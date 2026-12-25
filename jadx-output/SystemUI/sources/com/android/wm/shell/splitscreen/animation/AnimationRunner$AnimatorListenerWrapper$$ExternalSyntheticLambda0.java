package com.android.wm.shell.splitscreen.animation;

import android.animation.Animator;
import com.android.wm.shell.splitscreen.animation.AnimationRunner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AnimationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AnimationRunner.AnimatorListenerWrapper f$0;
    public /* synthetic */ Animator f$1;

    public /* synthetic */ AnimationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$onAnimationStart$2(this.f$1);
                break;
            case 1:
                this.f$0.lambda$onAnimationCancel$0(this.f$1);
                break;
            default:
                this.f$0.lambda$onAnimationEnd$1(this.f$1);
                break;
        }
    }
}
