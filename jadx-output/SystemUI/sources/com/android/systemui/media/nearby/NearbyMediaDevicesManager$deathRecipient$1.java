package com.android.systemui.media.nearby;

import android.os.IBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NearbyMediaDevicesManager$deathRecipient$1 implements IBinder.DeathRecipient {
    public /* synthetic */ NearbyMediaDevicesManager this$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied(IBinder iBinder) {
        NearbyMediaDevicesManager.access$binderDiedInternal(this.this$0, iBinder);
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
    }
}
