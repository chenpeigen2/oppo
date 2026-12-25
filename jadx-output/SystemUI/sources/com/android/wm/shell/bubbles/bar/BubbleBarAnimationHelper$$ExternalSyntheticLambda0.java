package com.android.wm.shell.bubbles.bar;

import android.animation.AnimatorSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleBarAnimationHelper$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BubbleBarAnimationHelper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((BubbleBarAnimationHelper) this.f$0).lambda$animateExpansionWhenTaskViewVisible$8((Runnable) this.f$1);
                break;
            case 1:
                BubbleBarAnimationHelper.lambda$animateCollapse$4((BubbleBarExpandedView) this.f$0, (Runnable) this.f$1);
                break;
            default:
                ((BubbleBarAnimationHelper) this.f$0).lambda$animateSwitch$7((AnimatorSet) this.f$1);
                break;
        }
    }
}
