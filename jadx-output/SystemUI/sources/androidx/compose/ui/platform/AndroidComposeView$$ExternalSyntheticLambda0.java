package androidx.compose.ui.platform;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class AndroidComposeView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AndroidComposeView f$0;

    public /* synthetic */ AndroidComposeView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        AndroidComposeView androidComposeView = this.f$0;
        switch (i) {
            case 0:
                AndroidComposeView.m4008$r8$lambda$TCv4mWygRVUofdfoGfRKeTcqM(androidComposeView);
                break;
            case 1:
                AndroidComposeView.m4009$r8$lambda$siqLHOlI886CP2DW48WrqJJzyI(androidComposeView);
                break;
            default:
                androidComposeView.invalidateDescendants();
                break;
        }
    }
}
