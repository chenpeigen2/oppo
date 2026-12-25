package com.oplus.systemui.qs.tiles;

import androidx.core.util.Consumer;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusWifiTile$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ OplusQSDetailInteractor f$0;

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        this.f$0.updateSwitchState(((Boolean) obj).booleanValue());
    }
}
