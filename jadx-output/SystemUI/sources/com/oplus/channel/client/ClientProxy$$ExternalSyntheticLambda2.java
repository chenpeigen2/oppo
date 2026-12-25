package com.oplus.channel.client;

import com.oplus.channel.client.data.CommandClient;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClientProxy$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClientProxy f$0;
    public /* synthetic */ CommandClient f$1;
    public /* synthetic */ byte[] f$2;

    public /* synthetic */ ClientProxy$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ClientProxy.m9904processRequest$lambda34(this.f$0, this.f$1, this.f$2);
                break;
            default:
                ClientProxy.m9906processRequestOnce$lambda32(this.f$0, this.f$1, this.f$2);
                break;
        }
    }
}
