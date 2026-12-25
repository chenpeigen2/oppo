package com.android.systemui.qs.tiles.base.domain.interactor;

import android.os.UserHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface QSTileDataInteractor extends QSTileAvailabilityInteractor {
    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    /* synthetic */ Flow availability(UserHandle userHandle);

    Flow tileData(UserHandle userHandle, Flow flow);
}
