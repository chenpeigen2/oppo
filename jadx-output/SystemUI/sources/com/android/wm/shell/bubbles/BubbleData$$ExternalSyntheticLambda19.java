package com.android.wm.shell.bubbles;

import java.util.Set;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BubbleData$$ExternalSyntheticLambda19 implements Predicate {
    public /* synthetic */ String f$0;
    public /* synthetic */ Set f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return BubbleData.lambda$removeBubblesWithInvalidShortcuts$2(this.f$0, this.f$1, (Bubble) obj);
    }
}
