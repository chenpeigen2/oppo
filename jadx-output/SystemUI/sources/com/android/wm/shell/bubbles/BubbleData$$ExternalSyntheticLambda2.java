package com.android.wm.shell.bubbles;

import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class BubbleData$$ExternalSyntheticLambda2 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    public /* synthetic */ BubbleData$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        Bubble bubble = (Bubble) obj;
        switch (i) {
            case 0:
                return BubbleData.lambda$hasAnyBubbleWithTaskId$10(i2, bubble);
            case 1:
                return BubbleData.lambda$getBubbleInStackWithTaskId$11(i2, bubble);
            default:
                return BubbleData.lambda$removeBubblesForUser$6(i2, bubble);
        }
    }
}
