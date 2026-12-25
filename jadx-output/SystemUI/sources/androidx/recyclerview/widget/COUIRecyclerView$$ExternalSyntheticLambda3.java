package androidx.recyclerview.widget;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class COUIRecyclerView$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUIRecyclerView f$0;

    public /* synthetic */ COUIRecyclerView$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        COUIRecyclerView cOUIRecyclerView = this.f$0;
        switch (i) {
            case 0:
                cOUIRecyclerView.mGradualStopHelper.trySnapToTargetExistingView();
                break;
            default:
                COUIRecyclerView.m4693$r8$lambda$X8GlrLhaWlVnwonyyXmy8frEqE(cOUIRecyclerView);
                break;
        }
    }
}
