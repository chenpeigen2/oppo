package com.android.wm.shell.bubbles;

import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class BubbleData$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ BubbleData$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((BubbleData) this.f$0).lambda$removeBubblesWithPackageName$5(this.f$1, (Bubble) obj);
                break;
            case 1:
                ((BubbleData) this.f$0).lambda$removeBubblesWithInvalidShortcuts$3(this.f$1, (Bubble) obj);
                break;
            default:
                BubbleData.lambda$trim$8((ArrayList) this.f$0, this.f$1, (Bubble) obj);
                break;
        }
    }
}
