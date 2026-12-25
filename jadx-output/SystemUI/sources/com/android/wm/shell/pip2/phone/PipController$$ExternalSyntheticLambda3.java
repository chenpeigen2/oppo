package com.android.wm.shell.pip2.phone;

import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipController f$0;
    public /* synthetic */ Rect f$1;

    public /* synthetic */ PipController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$onDisplayChange$2(this.f$1);
                break;
            case 1:
                this.f$0.lambda$refreshPipBoundsAfterDisplayRotated$3(this.f$1);
                break;
            default:
                this.f$0.lambda$onDisplayRemoved$1(this.f$1);
                break;
        }
    }
}
