package com.android.wm.shell.bubbles.transitions;

import android.os.IBinder;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.taskview.TaskViewTransitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1 implements TaskViewTransitions.ExternalTransition, BubbleViewInfoTask.Callback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewInfoTask.Callback
    public void onBubbleViewsReady(Bubble bubble) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((BubbleTransitions.ConvertToBubble) obj).onInflated(bubble);
                break;
            default:
                ((BubbleTransitions.LaunchOrConvertToBubble) obj).onInflated(bubble);
                break;
        }
    }

    @Override // com.android.wm.shell.taskview.TaskViewTransitions.ExternalTransition
    public IBinder start() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 1:
                return ((BubbleTransitions.BarToFloatingConversion) obj).lambda$new$0();
            default:
                return ((BubbleTransitions.JumpcutBubbleSwitchTransition) obj).lambda$onInflated$1();
        }
    }
}
