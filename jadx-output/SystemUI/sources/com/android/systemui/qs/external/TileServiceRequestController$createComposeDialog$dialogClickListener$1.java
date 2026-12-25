package com.android.systemui.qs.external;

import android.content.DialogInterface;
import com.android.systemui.qs.external.TileServiceRequestController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileServiceRequestController$createComposeDialog$dialogClickListener$1 implements DialogInterface.OnMultiChoiceClickListener {
    public /* synthetic */ TileServiceRequestController.SingleShotConsumer $responseHandler;

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
        TileServiceRequestController.SingleShotConsumer singleShotConsumer = this.$responseHandler;
        if (i == -1) {
            singleShotConsumer.accept(new TileServiceRequestController.TileRequestResponse.PositiveTileRequestResponse(z));
        } else {
            singleShotConsumer.accept(new TileServiceRequestController.TileRequestResponse.NegativeTileRequestResponse(0));
        }
    }
}
