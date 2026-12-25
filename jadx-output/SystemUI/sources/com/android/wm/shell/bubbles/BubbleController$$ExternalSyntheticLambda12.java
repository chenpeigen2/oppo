package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.Bubbles;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda12 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((Bubbles.SysuiProxy) obj2).onUnbubbleConversation((String) obj);
                break;
            default:
                ((BubbleController) obj).startBubbleDrag((String) obj2);
                break;
        }
    }
}
