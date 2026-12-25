package com.android.wm.shell.common.split;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitLayout$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitLayout f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ SplitLayout$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$populateTouchZones$0(this.f$1);
                break;
            default:
                this.f$0.lambda$populateTouchZones$1(this.f$1);
                break;
        }
    }
}
