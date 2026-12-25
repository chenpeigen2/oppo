package com.android.wm.shell.pip2.tv;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TvPipScheduler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TvPipScheduler f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ TvPipScheduler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$scheduleRemovePip$0(this.f$1);
                break;
            default:
                this.f$0.lambda$scheduleExitPipViaExpand$1(this.f$1);
                break;
        }
    }
}
