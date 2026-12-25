package com.oplus.splitremind;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SplitRemindView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitRemindView f$0;
    public /* synthetic */ View f$1;

    public /* synthetic */ SplitRemindView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$updateTipsPosition$1(this.f$1);
                break;
            default:
                this.f$0.lambda$addTips$0(this.f$1);
                break;
        }
    }
}
