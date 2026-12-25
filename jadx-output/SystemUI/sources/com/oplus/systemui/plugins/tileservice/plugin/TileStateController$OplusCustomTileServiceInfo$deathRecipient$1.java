package com.oplus.systemui.plugins.tileservice.plugin;

import android.os.IBinder;
import android.util.Log;
import com.oplus.systemui.plugins.tileservice.plugin.TileStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileStateController$OplusCustomTileServiceInfo$deathRecipient$1 implements IBinder.DeathRecipient {
    public /* synthetic */ TileStateController.OplusCustomTileServiceInfo this$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        Log.d("TileStateController", "target process died");
        this.this$0.setBindAppWhenListening(true);
    }
}
