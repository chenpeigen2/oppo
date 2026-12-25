package com.oplus.systemui.qs.res.domain.startable;

import com.android.systemui.CoreStartable;
import com.oplus.systemui.qs.res.domain.interactor.BaseQSResInteractor;
import com.oplus.systemui.qs.res.domain.interactor.SepQSResInteractor;
import com.oplus.systemui.qs.res.domain.interactor.SepQSTileResInteractor;
import com.oplus.systemui.qs.res.domain.interactor.StdQSResInteractor;
import com.oplus.systemui.qs.res.domain.interactor.StdQSTileResInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSResourcesStartable implements CoreStartable {
    private final BaseQSResInteractor baseQSResInteractor;
    private final SepQSResInteractor sepQSResInteractor;
    private final SepQSTileResInteractor sepQSTileResInteractor;
    private final StdQSResInteractor stdQSResInteractor;
    private final StdQSTileResInteractor stdQSTileResInteractor;

    public OplusQSResourcesStartable(BaseQSResInteractor baseQSResInteractor, StdQSResInteractor stdQSResInteractor, StdQSTileResInteractor stdQSTileResInteractor, SepQSResInteractor sepQSResInteractor, SepQSTileResInteractor sepQSTileResInteractor) {
        this.baseQSResInteractor = baseQSResInteractor;
        this.stdQSResInteractor = stdQSResInteractor;
        this.stdQSTileResInteractor = stdQSTileResInteractor;
        this.sepQSResInteractor = sepQSResInteractor;
        this.sepQSTileResInteractor = sepQSTileResInteractor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.baseQSResInteractor.init();
        this.stdQSResInteractor.init();
        this.stdQSTileResInteractor.init();
        this.sepQSResInteractor.init();
        this.sepQSTileResInteractor.init();
    }
}
