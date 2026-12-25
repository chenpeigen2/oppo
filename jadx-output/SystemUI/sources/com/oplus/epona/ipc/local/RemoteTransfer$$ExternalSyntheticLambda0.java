package com.oplus.epona.ipc.local;

import com.oplus.epona.Call$Callback;
import com.oplus.epona.ITransferCallback;
import com.oplus.epona.Response;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RemoteTransfer$$ExternalSyntheticLambda0 implements Call$Callback {
    public /* synthetic */ ITransferCallback f$0;

    @Override // com.oplus.epona.Call$Callback
    public final void onReceive(Response response) {
        RemoteTransfer.lambda$asyncCall$0(this.f$0, response);
    }
}
