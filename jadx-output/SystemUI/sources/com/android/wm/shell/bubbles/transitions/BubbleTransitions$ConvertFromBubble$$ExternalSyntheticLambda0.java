package com.android.wm.shell.bubbles.transitions;

import android.view.SurfaceControl;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.taskview.TaskViewTaskController;
import com.android.wm.shell.transition.ITransitionAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((BubbleTransitions.ConvertFromBubble) this.f$0).lambda$startAnimation$1((TaskViewTaskController) this.f$1);
                break;
            default:
                ((ITransitionAnimation.IFinishedCallback) this.f$0).onFinished((SurfaceControl.Transaction) this.f$1);
                break;
        }
    }
}
