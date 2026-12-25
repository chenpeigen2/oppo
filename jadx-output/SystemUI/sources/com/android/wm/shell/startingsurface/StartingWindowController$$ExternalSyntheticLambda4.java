package com.android.wm.shell.startingsurface;

import android.window.StartingWindowInfo;
import android.window.StartingWindowRemovalInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StartingWindowController$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StartingWindowController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ StartingWindowController$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$addStartingWindow$1(this.f$1, (StartingWindowInfo) this.f$2);
                break;
            default:
                this.f$0.lambda$removeStartingWindow$6(this.f$1, (StartingWindowRemovalInfo) this.f$2);
                break;
        }
    }
}
