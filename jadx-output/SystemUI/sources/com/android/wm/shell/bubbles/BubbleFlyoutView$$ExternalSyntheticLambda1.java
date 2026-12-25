package com.android.wm.shell.bubbles;

import android.graphics.PointF;
import com.android.wm.shell.bubbles.Bubble;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleFlyoutView$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleFlyoutView f$0;
    public /* synthetic */ PointF f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ BubbleFlyoutView$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$setupFlyoutStartingAsDot$3(this.f$1, this.f$2, (Runnable) this.f$3);
                break;
            default:
                this.f$0.lambda$animateUpdate$2((Bubble.FlyoutMessage) this.f$3, this.f$1, this.f$2);
                break;
        }
    }
}
