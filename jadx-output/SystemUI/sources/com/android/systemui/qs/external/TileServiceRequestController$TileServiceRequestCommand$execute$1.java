package com.android.systemui.qs.external;

import android.util.Log;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileServiceRequestController$TileServiceRequestCommand$execute$1 implements Consumer {
    public static final TileServiceRequestController$TileServiceRequestCommand$execute$1 INSTANCE = new TileServiceRequestController$TileServiceRequestCommand$execute$1();

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Log.d("TileServiceRequestController", "Response: " + ((Integer) obj));
    }
}
