package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleStackView;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda16 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                BubbleStackView.lambda$screenshotAnimatingOutBubbleIntoSurface$58((Consumer) obj);
                break;
            case 1:
                ((BubbleStackView.AnonymousClass5) obj).lambda$onReleasedInTarget$0();
                break;
            case 2:
                ((BubbleStackView.AnonymousClass7) obj).lambda$onCancel$0();
                break;
            default:
                ((Runnable) obj).run();
                break;
        }
    }
}
