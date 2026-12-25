package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$BubblesImpl$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleController.BubblesImpl f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ BubbleController$BubblesImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$onStatusBarStateChanged$17(this.f$1);
                break;
            case 1:
                this.f$0.lambda$onSensitiveNotificationProtectionStateChanged$22(this.f$1);
                break;
            case 2:
                this.f$0.lambda$onStatusBarVisibilityChanged$15(this.f$1);
                break;
            default:
                this.f$0.lambda$onNotificationPanelExpandedChanged$21(this.f$1);
                break;
        }
    }
}
