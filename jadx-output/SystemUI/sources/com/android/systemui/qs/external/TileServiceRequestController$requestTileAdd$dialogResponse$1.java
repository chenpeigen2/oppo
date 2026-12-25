package com.android.systemui.qs.external;

import android.content.ComponentName;
import com.android.internal.logging.InstanceId;
import com.android.systemui.qs.external.TileServiceRequestController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileServiceRequestController$requestTileAdd$dialogResponse$1 implements Consumer {
    public /* synthetic */ Consumer $callback;
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ InstanceId $instanceId;
    public /* synthetic */ String $packageName;
    public /* synthetic */ TileServiceRequestController this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        TileServiceRequestController.TileRequestResponse tileRequestResponse = (TileServiceRequestController.TileRequestResponse) obj;
        if (tileRequestResponse instanceof TileServiceRequestController.TileRequestResponse.PositiveTileRequestResponse) {
            TileServiceRequestController.access$addTile(this.this$0, this.$componentName, ((TileServiceRequestController.TileRequestResponse.PositiveTileRequestResponse) tileRequestResponse).getAsLarge());
        }
        this.this$0.dialogCanceller = null;
        this.this$0.eventLogger.logUserResponse(tileRequestResponse.getResult(), this.$packageName, this.$instanceId);
        this.$callback.accept(Integer.valueOf(tileRequestResponse.getResult()));
    }
}
