package com.android.systemui.qs.tiles;

import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CastTile$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ CastTile f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DefaultConnectionModel defaultConnectionModel = (DefaultConnectionModel) obj;
        this.f$0.setCastTransportAllowed((defaultConnectionModel.getWifi().isDefault || defaultConnectionModel.getEthernet().isDefault) && !defaultConnectionModel.getMobile().isDefault);
    }
}
