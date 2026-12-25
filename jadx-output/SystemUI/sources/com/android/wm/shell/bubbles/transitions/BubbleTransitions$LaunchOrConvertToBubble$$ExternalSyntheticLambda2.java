package com.android.wm.shell.bubbles.transitions;

import com.android.wm.shell.bubbles.transitions.BubbleTransitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleTransitions.LaunchOrConvertToBubble f$0;

    public /* synthetic */ BubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        BubbleTransitions.LaunchOrConvertToBubble launchOrConvertToBubble = this.f$0;
        switch (i) {
            case 0:
                launchOrConvertToBubble.cleanup();
                break;
            default:
                launchOrConvertToBubble.lambda$surfaceCreated$1();
                break;
        }
    }
}
