package com.oplus.splitscreen;

import com.android.wm.shell.splitscreen.SplitScreenController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class StackDividerService$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ StackDividerService$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StackDividerService.lambda$exitSplitScreen$7(this.f$0, this.f$1, this.f$2);
                break;
            default:
                StackDividerService.lambda$breakPairedTaskInRecent$8(this.f$0, this.f$1, this.f$2);
                break;
        }
    }
}
