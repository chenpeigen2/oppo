package com.android.systemui.qs.external;

import android.content.DialogInterface;
import com.android.systemui.qs.external.TileServiceRequestController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileServiceRequestController$createComposeDialog$1$2 implements DialogInterface.OnDismissListener {
    public /* synthetic */ TileServiceRequestController.SingleShotConsumer $responseHandler;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.$responseHandler.accept(new TileServiceRequestController.TileRequestResponse.NegativeTileRequestResponse(3));
    }
}
