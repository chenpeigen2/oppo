package com.oplus.systemui.volume.eximpl;

import android.content.Context;
import android.content.Intent;
import com.oplusos.systemui.common.receiver.IReceiverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusVolumeControllerExImpl$headsetPlugReceiver$1 implements IReceiverListener {
    public /* synthetic */ OplusVolumeControllerExImpl this$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        OplusVolumeControllerExImpl.access$notifyStateChanged(this.this$0);
    }
}
