package com.oplus.systemui.edgepanel;

import android.os.IBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class EdgePanelHelper$$ExternalSyntheticLambda1 implements IBinder.DeathRecipient {
    public /* synthetic */ EdgePanelHelper f$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f$0.rebindService();
    }
}
