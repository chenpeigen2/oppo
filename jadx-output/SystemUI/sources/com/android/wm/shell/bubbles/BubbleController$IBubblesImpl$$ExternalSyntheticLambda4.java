package com.android.wm.shell.bubbles;

import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleController$IBubblesImpl$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleBarLocation f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ BubbleController$IBubblesImpl$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((BubbleController) obj).setBubbleBarLocation(this.f$0, this.f$1);
                break;
            default:
                ((BubbleController) obj).stopBubbleDrag(this.f$0, this.f$1);
                break;
        }
    }
}
