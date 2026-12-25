package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleController;
import java.util.function.IntConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleController$BubblesImpl$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ BubbleController$BubblesImpl$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((BubbleController.BubblesImpl) this.f$0).lambda$onUserRemoved$20(this.f$1);
                break;
            case 1:
                ((BubbleController.BubblesImpl) this.f$0).lambda$onUserChanged$18(this.f$1);
                break;
            default:
                ((IntConsumer) this.f$0).accept(this.f$1);
                break;
        }
    }
}
