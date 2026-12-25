package com.oplus.systemui.statusbar.phone;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.oplusos.systemui.common.receiver.IReceiverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPhoneStatusBarPolicyExImpl$headsetPlugReceiver$1 implements IReceiverListener {
    public /* synthetic */ OplusPhoneStatusBarPolicyExImpl this$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) throws Resources.NotFoundException {
        this.this$0.updateHeadsetPlug();
    }
}
