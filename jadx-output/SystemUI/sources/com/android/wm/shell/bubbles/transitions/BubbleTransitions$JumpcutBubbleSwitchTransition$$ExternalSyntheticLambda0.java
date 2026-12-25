package com.android.wm.shell.bubbles.transitions;

import com.android.wm.shell.bubbles.transitions.BubbleTransitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleTransitions.JumpcutBubbleSwitchTransition f$0;

    public /* synthetic */ BubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        BubbleTransitions.JumpcutBubbleSwitchTransition jumpcutBubbleSwitchTransition = this.f$0;
        switch (i) {
            case 0:
                jumpcutBubbleSwitchTransition.startAnimationIfReady();
                break;
            case 1:
                jumpcutBubbleSwitchTransition.cleanup();
                break;
            default:
                jumpcutBubbleSwitchTransition.lambda$surfaceCreated$2();
                break;
        }
    }
}
