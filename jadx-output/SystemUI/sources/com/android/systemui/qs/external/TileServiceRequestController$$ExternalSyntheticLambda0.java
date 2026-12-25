package com.android.systemui.qs.external;

import com.android.systemui.qs.external.TileServiceRequestController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TileServiceRequestController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TileServiceRequestController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TileServiceRequestController tileServiceRequestController = this.f$0;
        TileServiceRequestController.TileServiceRequestCommand tileServiceRequestCommand = new TileServiceRequestController.TileServiceRequestCommand();
        tileServiceRequestCommand.this$0 = tileServiceRequestController;
        VarHandle.storeStoreFence();
        return tileServiceRequestCommand;
    }
}
