package com.oplus.channel.client;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClientProxy$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClientProxy f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ byte[] f$2;

    public /* synthetic */ ClientProxy$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ClientProxy.m9900processObserve$lambda28(this.f$0, this.f$1, this.f$2);
                break;
            default:
                ClientProxy.m9902processReplaceObserve$lambda30(this.f$0, this.f$1, this.f$2);
                break;
        }
    }
}
