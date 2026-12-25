package com.android.wm.shell.bubbles;

import android.content.pm.PackageManager;
import android.content.res.Resources;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda17 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Runnable f$2;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda17(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$updateExpandedBubble$57(this.f$1, this.f$2);
                break;
            default:
                this.f$0.lambda$updateExpandedBubble$56(this.f$1, this.f$2);
                break;
        }
    }
}
