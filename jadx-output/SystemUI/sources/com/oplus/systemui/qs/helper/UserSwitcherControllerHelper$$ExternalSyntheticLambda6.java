package com.oplus.systemui.qs.helper;

import android.content.Context;
import android.content.Intent;
import com.oplusos.systemui.common.receiver.IReceiverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda6 implements IReceiverListener {
    public /* synthetic */ UserSwitcherControllerHelper f$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        this.f$0.dismissAllDialog();
    }
}
