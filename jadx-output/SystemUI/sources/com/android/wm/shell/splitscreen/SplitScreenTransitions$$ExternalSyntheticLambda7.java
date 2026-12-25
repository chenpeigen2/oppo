package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitScreenTransitions$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SplitScreenTransitions$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((SplitScreenTransitions) this.f$0).lambda$startDismissAnimation$6((Animator) this.f$1);
                break;
            case 1:
                ((SplitScreenTransitions.AnonymousClass1) this.f$0).lambda$onAnimationEnd$0((Animator) this.f$1);
                break;
            case 2:
                ((SplitScreenTransitions.AnonymousClass2) this.f$0).lambda$onAnimationEnd$0((Animator) this.f$1);
                break;
            default:
                ((SplitScreenTransitions.AnonymousClass3) this.f$0).lambda$onAnimationEnd$0((ValueAnimator) this.f$1);
                break;
        }
    }
}
