package com.android.wm.shell.bubbles;

import android.content.LocusId;
import android.view.View;
import com.android.wm.shell.taskview.TaskViewTaskController;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class BubbleData$$ExternalSyntheticLambda1 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BubbleData$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return BubbleData.lambda$hasBubbleInStackWithTaskView$0((TaskViewTaskController) obj2, (Bubble) obj);
            case 1:
                return ((BubbleData) obj2).lambda$trim$7((Bubble) obj);
            case 2:
                return BubbleData.lambda$getBubbleInStackWithView$14((View) obj2, (Bubble) obj);
            default:
                return BubbleData.lambda$getBubbleInStackWithLocusId$13((LocusId) obj2, (Bubble) obj);
        }
    }
}
