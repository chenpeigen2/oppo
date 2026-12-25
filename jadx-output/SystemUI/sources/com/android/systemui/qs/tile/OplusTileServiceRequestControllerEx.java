package com.android.systemui.qs.tile;

import android.app.Dialog;
import android.content.Context;
import com.android.systemui.qs.external.TileData;
import com.android.systemui.qs.external.TileServiceRequestController;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusTileServiceRequestControllerEx {
    public Dialog createTileRequestDialog(Context context, TileData tileData, TileServiceRequestController.SingleShotConsumer singleShotConsumer, Function2 function2) {
        return (Dialog) function2.invoke(tileData, singleShotConsumer);
    }
}
