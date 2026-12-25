package com.oplus.systemui.qs.impl;

import android.content.DialogInterface;
import com.android.systemui.qs.external.TileServiceRequestController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusTileServiceRequestControllerExImpl$createTileRequestDialog$dialogClickListener$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ TileServiceRequestController.SingleShotConsumer $dialogResponse;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        TileServiceRequestController.SingleShotConsumer singleShotConsumer = this.$dialogResponse;
        if (i == -1) {
            singleShotConsumer.accept(new TileServiceRequestController.TileRequestResponse.PositiveTileRequestResponse(false));
        } else {
            singleShotConsumer.accept(new TileServiceRequestController.TileRequestResponse.NegativeTileRequestResponse(0));
        }
    }
}
