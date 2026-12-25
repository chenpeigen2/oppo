package com.android.wm.shell.bubbles;

import android.graphics.Rect;
import com.android.wm.shell.bubbles.BubbleController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleController$2$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleController.AnonymousClass2 f$0;
    public /* synthetic */ Rect f$1;

    public /* synthetic */ BubbleController$2$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$onStopFinished$1(this.f$1);
                break;
            default:
                this.f$0.lambda$onStartFinished$0(this.f$1);
                break;
        }
    }
}
