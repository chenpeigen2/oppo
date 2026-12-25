package com.android.wm.shell.bubbles.transitions;

import android.graphics.Rect;
import android.os.IBinder;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.taskview.TaskViewTransitions;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2 implements TaskViewTransitions.ExternalTransition, BubbleViewInfoTask.Callback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewInfoTask.Callback
    public void onBubbleViewsReady(Bubble bubble) {
        switch (this.$r8$classId) {
            case 3:
                ((BubbleTransitions.JumpcutBubbleSwitchTransition) this.f$0).lambda$new$0((Consumer) this.f$1, bubble);
                break;
            default:
                ((BubbleTransitions.LaunchNewTaskBubbleForExistingTransition) this.f$0).lambda$new$0((Consumer) this.f$1, bubble);
                break;
        }
    }

    @Override // com.android.wm.shell.taskview.TaskViewTransitions.ExternalTransition
    public IBinder start() {
        switch (this.$r8$classId) {
            case 0:
                return ((BubbleTransitions.ConvertToBubble) this.f$0).lambda$onInflated$0((WindowContainerTransaction) this.f$1);
            case 1:
                return ((BubbleTransitions.ConvertFromBubble) this.f$0).lambda$new$0((WindowContainerTransaction) this.f$1);
            case 2:
                return ((BubbleTransitions.DraggedBubbleIconToFullscreen) this.f$0).lambda$new$0((WindowContainerTransaction) this.f$1);
            default:
                return ((BubbleTransitions.LaunchOrConvertToBubble) this.f$0).lambda$onInflated$0((Rect) this.f$1);
        }
    }
}
