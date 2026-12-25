package com.android.wm.shell.startingsurface;

import android.window.StartingWindowRemovalInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StartingWindowController$$ExternalSyntheticLambda10 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StartingWindowController f$0;
    public /* synthetic */ StartingWindowRemovalInfo f$1;

    public /* synthetic */ StartingWindowController$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$removeStartingWindowInner$7(this.f$1);
                break;
            default:
                this.f$0.lambda$removeStartingWindowInner$8(this.f$1);
                break;
        }
    }
}
