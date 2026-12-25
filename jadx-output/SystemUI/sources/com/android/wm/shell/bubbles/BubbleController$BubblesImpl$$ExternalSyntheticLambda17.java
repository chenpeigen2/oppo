package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleController;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BubbleController$BubblesImpl$$ExternalSyntheticLambda17 implements IntConsumer {
    public /* synthetic */ Executor f$0;
    public /* synthetic */ IntConsumer f$1;

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        BubbleController.BubblesImpl.lambda$handleDismissalInterception$6(this.f$0, this.f$1, i);
    }
}
