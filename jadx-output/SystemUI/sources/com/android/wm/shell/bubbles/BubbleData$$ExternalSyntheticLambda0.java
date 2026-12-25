package com.android.wm.shell.bubbles;

import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class BubbleData$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;

    public /* synthetic */ BubbleData$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        String str = this.f$0;
        Bubble bubble = (Bubble) obj;
        switch (i) {
            case 0:
                return BubbleData.lambda$getSuppressedBubbleWithKey$16(str, bubble);
            case 1:
                return BubbleData.lambda$getBubbleInStackWithKey$12(str, bubble);
            case 2:
                return BubbleData.lambda$getPendingBubbleWithKey$17(str, bubble);
            case 3:
                return BubbleData.lambda$removeBubblesWithPackageName$4(str, bubble);
            case 4:
                return BubbleData.lambda$hasSuppressedBubbleWithKey$1(str, bubble);
            default:
                return BubbleData.lambda$getOverflowBubbleWithKey$15(str, bubble);
        }
    }
}
