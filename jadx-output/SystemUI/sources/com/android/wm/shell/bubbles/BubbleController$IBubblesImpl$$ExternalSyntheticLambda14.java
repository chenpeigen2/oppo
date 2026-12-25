package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleController$IBubblesImpl$$ExternalSyntheticLambda14 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ BubbleController$IBubblesImpl$$ExternalSyntheticLambda14(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((BubbleController.IBubblesImpl) this.f$0).lambda$updateBubbleBarTopToScreenBottom$13(this.f$1, (BubbleController) obj);
                break;
            default:
                ((BubbleController) obj).expandStackAndSelectBubbleFromLauncher((String) this.f$0, this.f$1);
                break;
        }
    }
}
