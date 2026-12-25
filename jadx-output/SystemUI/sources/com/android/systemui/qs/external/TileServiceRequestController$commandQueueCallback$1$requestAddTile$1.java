package com.android.systemui.qs.external;

import android.os.RemoteException;
import android.util.Log;
import com.android.internal.statusbar.IAddTileResultCallback;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileServiceRequestController$commandQueueCallback$1$requestAddTile$1 implements Consumer {
    public /* synthetic */ IAddTileResultCallback $callback;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        try {
            this.$callback.onTileRequest(((Integer) obj).intValue());
        } catch (RemoteException e) {
            Log.e("TileServiceRequestController", "Couldn't respond to request", e);
        }
    }
}
