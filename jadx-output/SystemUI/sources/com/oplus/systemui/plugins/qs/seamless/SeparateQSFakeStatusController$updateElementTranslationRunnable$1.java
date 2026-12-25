package com.oplus.systemui.plugins.qs.seamless;

import com.oplus.systemui.plugins.qs.seamless.SeparateQSFakeStatusController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeparateQSFakeStatusController$updateElementTranslationRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SeparateQSFakeStatusController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                SeparateQSFakeStatusController separateQSFakeStatusController = this.this$0;
                SeparateQSFakeStatusController.Companion companion = SeparateQSFakeStatusController.Companion;
                separateQSFakeStatusController.updateElementTranslation$1();
                break;
            default:
                SeparateQSFakeStatusController separateQSFakeStatusController2 = this.this$0;
                SeparateQSFakeStatusController.Companion companion2 = SeparateQSFakeStatusController.Companion;
                separateQSFakeStatusController2.updateElementTranslation$1();
                break;
        }
    }
}
