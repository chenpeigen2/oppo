package com.android.systemui.qs.tiles.base.domain.interactor;

import android.os.UserHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileAvailabilityInteractor$Companion$AlwaysAvailableInteractor$1 implements QSTileAvailabilityInteractor {
    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }
}
