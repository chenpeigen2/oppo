package com.android.systemui.qs.tiles.impl.saver.domain.interactor;

import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DataSaverTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DataSaverTileDataInteractor f$0;
    public /* synthetic */ DataSaverTileDataInteractor$tileData$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DataSaverTileDataInteractor dataSaverTileDataInteractor = this.f$0;
        ((DataSaverControllerImpl) dataSaverTileDataInteractor.dataSaverController).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
